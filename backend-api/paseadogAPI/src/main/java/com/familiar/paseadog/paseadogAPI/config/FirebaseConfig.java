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
    private static final String FIREBASE_CONFIG_ENV = "ewogICJ0eXBlIjogInNlcnZpY2VfYWNjb3VudCIsCiAgInByb2plY3RfaWQiOiAicGFzZWFkb2ctZyIsCiAgInByaXZhdGVfa2V5X2lkIjogImY3N2ZjNTVjYTg4OTU5YzI3MjUxMGIyZjBmOTU4MjdhZjVkZGQxMWYiLAogICJwcml2YXRlX2tleSI6ICItLS0tLUJFR0lOIFBSSVZBVEUgS0VZLS0tLS1cbk1JSUV2QUlCQURBTkJna3Foa2lHOXcwQkFRRUZBQVNDQktZd2dnU2lBZ0VBQW9JQkFRQ0kvcWs0WmJDS0Y1K2hcblhmNTNkenZ5b0FTVHVCNU1ORGVhUW9MRnlnblk2WFhDV1U1T2lGbnQzVkhxQUd6YmlVRnZyV01ad0MyMDQ1SUFcbmZKMU1XbnVyV1ZTSDNJc29Md3dEMkF5S2Z1OU1GZHo0aCtsZFE1TmQvY2ZSM3dvcUkwUzZOcFdOYjE0T3pnMlpcbk1OWTI0NDFvRjAvZUNlOENVVDBqVDVnYm16emNSQzUzaE91RUNIOENlenY0UllrY01CVGp4THFodGMwdk9rNWpcbkVMUXBKMGJpUk4yZU81cHlHTHMzdHVJSHZLMjRLc2NWYjNZbTNUQUJHQlBDZjJRM3FWMW9CempHZDNlWFNwRFZcbmFFNTl1dmV4em9NVmhIR3ZzZCtPSmNTNldTZXltM3BJV1lLNDZJNTZpOHRlQWJzNnR5MG15N3l3TGl0ZzBtR3lcbnJ4QlNDN3NaQWdNQkFBRUNnZ0VBS2NFc3hLTEI3eVVLSTMzcG5ISDhGSlJQTU5MeWNSbU5SUGcyc2FCRjVoWXFcbkxVVlpCN2lwYUVXSHZRSEtMQk9tblNwRXhVbDg1T0JqMU1BbWxXb1N2WVFwcm9zNjR0R01JUFBOeHJ5dnBRb1lcbjRxdFNKbm45UmEyZkpNbU5hSkI5VnlCaDdzemQ1emRJajhPQjF4TCtPNWEzWWg2MitZYlhVcGJrN3EwZkhLYzlcbkxvUlBWaVlucktsdlRTa29yUnBKZEE3VUVDM1RSUW9WSE5PUWZ4M3FzYks1WkdKS1k3OHFEU0JzZlUwOGlUcEVcbkxKVGhZQy9nU081L0pva2d4bjZSekZWbU1zRGRQRGNFenpacDk0K2dyMkdNZ3czeWh0anhsd1YzYXplMng1QjZcbmR6ZThyRTROMW9vemkvY1FaOHhHelMrYmthZFZrSUNFN0hkS2pXelBiUUtCZ1FDL2dsWVlyZ1F3azNyMEVCbWZcbkdmRlhhcDYwR3djbjV3dHFieXRKVDE0UDhFVkxPVjJOcVlKOHJHQzJPMU5obC9iVTZzNTVGRy9tZ0dFUGN3YzVcblljSldoT0wranVJWnIxSjB5NHJCTER3dm1GdmtYdkNyR2R5aEN2SnB1WmdUS0IyK1BqNEQrTWtZRXN0aWNjM0NcbnVXYnJJL21YTmJaUnZWRnBCK0pha2JLeGZ3S0JnUUMzSUx6K1duT0dyREk1c3ZxcUNtakxrUUlqbXdYTk4rcEZcbmdtb1k5ZCtZQk02UDdwUmZvRFdXcHBQTzZWY3d2cXp2MWdFRkFSVm0wTVE5N2t0MkNEQW12OGVTMW9PZDVUKzVcbm9sajdGbjdYc2thWkt6K1h1RUF6ZW5XWWlXV2N3a2Ftb0xmNjZWc0VTS2pRZitaYUp2T3EwSU5FVmdWSThxclNcbnNZbkNRM0F2WndLQmdIYVBmVGZJTzhYSytCcXpBUG16dU9zU2tmQVVyNGh2akd5M0tFZzVmNVZFZmRIRlVQckxcbno0SFp3Z0h2bG41Yjh5NzdzeG5Zb2pKRWxsSlhOMGk2RWZNNFQ4T2l0NjJKRWZaR3NMOUk0SFhpMERrQTRlUTdcbm5aQ0IwM1BLdDdCY2JKV0R1U2NDVlpTMnhmMUxVVVJWUGJjalRYamtndHYxNWJtdGJOLy9SVzZIQW9HQVNJdDFcbmt5VnQ0b25Razc3dFFmTkJ0SExMY0NOM1Z1YXhyYnVPSURrMnpGZ0xKRVdWRFpTLzVlQXphYUpTWWdNSEt6T1Jcbno5T3dFTHpmSU5HSG4waDdHcjZhWnZjSHlNTUtUWldjdmtzWkVJV1ZKaFJWNnRxWXhFdmN6Z0tQK0Z1VjlXaHhcbnVibzd6aVNpaTRZL1VMTmhqK2R1T09JQzBmVWY2cnRlSVZEcDNqMENnWUFrNkJhbzRwcFFuaXZMLytRdVFrUW1cbnlZMTdKU3RTUGF0eXpleEJFWFRKaGpTOHpLVHR3MGpsZzh2em1XZjYwdkZYWklMSkUya3dwaWpHa0tjaTFNeHpcbi81NWdoL2trazVJUUIrMUd1UlVCS0pjbGZhR2RrWlJBQUN1WXBsL0Y4emcyQSt3UmpKQlg2NDJMUGN0bHNyZkJcblVjK0FDelR5a2FXRnpmZkoza1RkaHc9PVxuLS0tLS1FTkQgUFJJVkFURSBLRVktLS0tLVxuIiwKICAiY2xpZW50X2VtYWlsIjogImZpcmViYXNlLWFkbWluc2RrLWZic3ZjQHBhc2VhZG9nLWcuaWFtLmdzZXJ2aWNlYWNjb3VudC5jb20iLAogICJjbGllbnRfaWQiOiAiMTA0NTc5MjY5MTU0ODY2MzU0NzQ2IiwKICAiYXV0aF91cmkiOiAiaHR0cHM6Ly9hY2NvdW50cy5nb29nbGUuY29tL28vb2F1dGgyL2F1dGgiLAogICJ0b2tlbl91cmkiOiAiaHR0cHM6Ly9vYXV0aDIuZ29vZ2xlYXBpcy5jb20vdG9rZW4iLAogICJhdXRoX3Byb3ZpZGVyX3g1MDlfY2VydF91cmwiOiAiaHR0cHM6Ly93d3cuZ29vZ2xlYXBpcy5jb20vb2F1dGgyL3YxL2NlcnRzIiwKICAiY2xpZW50X3g1MDlfY2VydF91cmwiOiAiaHR0cHM6Ly93d3cuZ29vZ2xlYXBpcy5jb20vcm9ib3QvdjEvbWV0YWRhdGEveDUwOS9maXJlYmFzZS1hZG1pbnNkay1mYnN2YyU0MHBhc2VhZG9nLWcuaWFtLmdzZXJ2aWNlYWNjb3VudC5jb20iLAogICJ1bml2ZXJzZV9kb21haW4iOiAiZ29vZ2xlYXBpcy5jb20iCn0=";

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