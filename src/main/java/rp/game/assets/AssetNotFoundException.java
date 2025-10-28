package rp.game.assets;

public class AssetNotFoundException extends Exception {
    private static String formatMessage(final String key) {
        return String.format("Could not find Asset for key: '%s'", key);
    }

    public AssetNotFoundException(final String key) {
        super(formatMessage(key));
    }

    public AssetNotFoundException(final String key, final Exception e) {
        super(formatMessage(key), e);
    }
}
