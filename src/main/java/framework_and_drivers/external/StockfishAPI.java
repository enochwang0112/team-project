package framework_and_drivers.external;

import entities.ComputerEval;
import usecases.api_interfaces.IComputerEvaluation;
import utils.JSONParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class StockfishAPI implements IComputerEvaluation {
    private static final double MATE_EVAL = 10.0;
    private static final int REQUEST_TIMEOUT_SECONDS = 20;

    private HttpClient client;

    public StockfishAPI(final HttpClient client) {
        this.client = client;
    }

    @Override
    public ComputerEval getEvaluation(final String fen, final int depth) {
        String payload = "?fen=" + fen.replace(" ", "%20") + "&depth=" + depth;
        return convertToEntity(callStockfishAPI(payload), fen);
    }

    private ComputerEval convertToEntity(final String body, final String fen) {
        String description =
                String.valueOf(JSONParser.findProperty("continuation", body));
        String move = String.valueOf(JSONParser.findProperty("bestmove", body));
        Object evalValue = JSONParser.findProperty("evaluation", body);
        Object mateValue = JSONParser.findProperty("mate", body);

        double eval;
        if (evalValue instanceof Number) {
            // Whole numbers come back as Integer, decimals as BigDecimal
            eval = ((Number) evalValue).doubleValue();
        } else if (mateValue instanceof Number) {
            // Forced mate: "evaluation" is null, so fill the bar for the
            // winning side
            int mate = ((Number) mateValue).intValue();
            if (mate == 0) {
                // Already checkmate: the side to move has lost
                boolean whiteToMove = fen.split(" ")[1].equals("w");
                eval = whiteToMove ? -MATE_EVAL : MATE_EVAL;
            } else {
                eval = mate > 0 ? MATE_EVAL : -MATE_EVAL;
            }
        } else {
            throw new IllegalStateException(
                    "No evaluation in Stockfish response: " + body);
        }

        return new ComputerEval(eval, move, description);
    }

    private String callStockfishAPI(final String payload) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://stockfish.online/api/s/v2.php"
                            + payload))
                    .GET()
                    .timeout(Duration.ofSeconds(REQUEST_TIMEOUT_SECONDS))
                    .build();
            return client
                    .send(request, HttpResponse.BodyHandlers.ofString())
                    .body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
