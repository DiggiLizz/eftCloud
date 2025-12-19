package cl.duoc.cdy2204.eventos_servicio.servicio;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import java.io.InputStream;
@Service
public class AlmacenamientoS3Servicio implements AlmacenamientoServicio {
    private final S3Client s3; private final String bucket;
    public AlmacenamientoS3Servicio(S3Client s3){ this.s3=s3; this.bucket=System.getenv().getOrDefault("EVENT_TICKETS_BUCKET","tickets-bucket"); }
    @Override public void subir(String clave, InputStream contenido, long largo, String tipo){
        s3.putObject(PutObjectRequest.builder().bucket(bucket).key(clave).contentType(tipo).build(),
        RequestBody.fromInputStream(contenido,largo));
    }
    @Override public InputStream descargar(String clave){
        return s3.getObject(GetObjectRequest.builder().bucket(bucket).key(clave).build());
    }
    @Override public void eliminar(String clave){
        s3.deleteObject(DeleteObjectRequest.builder().bucket(bucket).key(clave).build());
    }
    @Override public void copiar(String origen, String destino){
        s3.copyObject(CopyObjectRequest.builder().copySource(bucket+"/"+origen).destinationBucket(bucket).destinationKey(destino).build());
    }
}
