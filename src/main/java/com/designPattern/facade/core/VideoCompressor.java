package com.designPattern.facade.core;

import java.io.File;

public class VideoCompressor {

    private static VideoCompressor videoCompressor = new VideoCompressor();

    private VideoCompressor() {
    }

    public static VideoCompressor getInstance() {
        return videoCompressor;
    }

    ;

    public File compressorVideo(File file) {
        //throw new RuntimeException("Não foi possível comprimir o vídeo");
        return file;
    }
}
