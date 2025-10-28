package rp.game.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URISyntaxException;

public class FileUtils {
    public static BufferedReader readFile(final String path) throws URISyntaxException, FileNotFoundException {
        return new BufferedReader(new FileReader(new File(FileUtils.class.getClassLoader().getResource(path).toURI())));
    }
}
