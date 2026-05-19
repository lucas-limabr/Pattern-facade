package com.designPattern.facade.core;

import java.io.File;

public class VideoConverter {

    private static VideoConverter videoConverter = new VideoConverter();

    private VideoConverter() {
    }

    public static VideoConverter getInstance() {
        return videoConverter;
    }

    ;

    public File convertVideo(File file) {
        //conversão para .mp4, por, exemplo
        //throw new RuntimeException("Não foi possível converter o vídeo");
        return file;
    }
}
