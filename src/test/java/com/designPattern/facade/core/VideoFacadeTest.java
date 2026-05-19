package com.designPattern.facade.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class VideoFacadeTest {

    File mockFile;
    String destination;

    @BeforeEach
    void setUp() {
        destination = "https://cloud-videos.com";
    }

    @Test
    void deveInvalidarVideoPorFormatoArquivoInsuportado() {
        mockFile = Mockito.spy(new File("uploads/video.jpeg"));
        Mockito.doReturn(true).when(mockFile).exists();

        assertFalse(VideoFacade.uploadVideo(mockFile, destination));
    }

    @Test
    void deveValidarVideoPorFormatoArquivoSuportado() {
        mockFile = Mockito.spy(new File("uploads/video.mkv"));
        Mockito.doReturn(true).when(mockFile).exists();

        assertTrue(VideoFacade.uploadVideo(mockFile, destination));
    }

    @Test
    void deveInvalidarVideoPorDestinoVazio() {
        mockFile = Mockito.spy(new File("uploads/video.mkv"));
        Mockito.doReturn(true).when(mockFile).exists();

        assertFalse(VideoFacade.uploadVideo(mockFile, ""));
    }

    @Test
    void deveValidarVideoPorDestinoInformado() {
        mockFile = Mockito.spy(new File("uploads/video.mkv"));
        Mockito.doReturn(true).when(mockFile).exists();

        assertTrue(VideoFacade.uploadVideo(mockFile, destination));
    }
}