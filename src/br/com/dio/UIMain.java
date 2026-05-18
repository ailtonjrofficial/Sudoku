package br.com.dio;

import br.com.dio.ui.custom.screem.MainScreem;

import java.util.stream.Stream;

import static java.util.stream.Collectors.toMap;

public class UIMain {

    public static void main(String[] args) {
        final var gameConfig = Stream.of(args)
                .collect(toMap(k -> k.split(";")[0],v -> v.split(";")[1]));
        var mainScree = new MainScreem(gameConfig);
        mainScree.buildMainScreem();
    }
}
