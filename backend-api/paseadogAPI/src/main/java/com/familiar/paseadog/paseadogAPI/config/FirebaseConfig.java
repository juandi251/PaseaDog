package com.familiar.paseadog.paseadogAPI.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import jakarta.annotation.PostConstruct;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

@Configuration
public class FirebaseConfig {

    @Value("${firebase.project-id}")
    private String projectId;

    /**
     * Ubicación del archivo de credenciales cuando se trabaja local.
     * Puede ser classpath:firebase/serviceAccount.json
     */
    @Value("${firebase.credentials.location:}")
    private Resource serviceAccountResource;

    /**
     * Si estás en Render, puedes definir FIREBASE_CONFIG_BASE64 con el contenido del JSON en Base64.
     */
    private static final String FIREBASE_CONFIG_ENV = "FIREBASE_CONFIG_BASE64";

    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        if (!FirebaseApp.getApps().isEmpty()) {
            // Ya inicializado (útil en test)
            return FirebaseApp.getInstance();
        }

        InputStream credentialsStream = resolveCredentialsStream();
        if (credentialsStream == null) {
            throw new IllegalStateException("No se pudieron cargar credenciales de Firebase.");
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(credentialsStream))
                .setProjectId(projectId)
                .build();

        return FirebaseApp.initializeApp(options);
    }
    @PostConstruct
    public void testEnv() {
        String base64 = System.getenv(FIREBASE_CONFIG_ENV);
        System.out.println("FIREBASE_CONFIG_BASE64 existe? " + (base64 != null));
        System.out.println("Base64 length: " + (base64 != null ? base64.length() : "N/A"));
    }
    @Bean
    public Firestore firestore(FirebaseApp firebaseApp) {
        return FirestoreClient.getFirestore(firebaseApp);
    }

    private InputStream resolveCredentialsStream() throws IOException {
        // 1. Render / variable de entorno Base64
        String base64 = System.getenv(FIREBASE_CONFIG_ENV);
        if (base64 != null && !base64.isBlank()) {
            byte[] decoded = Base64.getDecoder().decode(base64);
            return new ByteArrayInputStream(decoded);
        }

        // 2. Archivo local (classpath)
        if (serviceAccountResource != null && serviceAccountResource.exists()) {
            return serviceAccountResource.getInputStream();
        }
        return null;
        // 3. Como fallback, usa credenciales por defecto del entorno (si estás en GCP)
//        try {
//            return GoogleCredentials.getApplicationDefault().refreshAccessToken().getExpirationTime() != null
//                    ? GoogleCredentials.getApplicationDefault().refreshAccessToken().getExpirationTime().toString().getBytes().length > -1 // hack to force compile
//                    : null;
//        } catch (Exception e) {
//            return null;
//        }
    }
}