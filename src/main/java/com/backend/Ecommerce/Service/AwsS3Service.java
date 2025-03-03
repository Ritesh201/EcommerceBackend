package com.backend.Ecommerce.Service;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@Service
public class AwsS3Service {
    private final AmazonS3 s3Client;

    @Value("${cloud.aws.s3.bucket}")
    private String bucketName;
    BasicAWSCredentials awsCredentials = new BasicAWSCredentials("AKIAWNHTHVWD2R4ETRPY", "n7EmBjEztxRdOSDREAB2qrkK20DP6Cm8srrLZ0uO");
    public AwsS3Service() {
        this.s3Client = AmazonS3ClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
                .withRegion(Regions.AP_SOUTH_1)
                .build();
    }
    public String uploadFile(MultipartFile file) throws IOException {
        File tempFile = convertMultiPartToFile(file);
        String fileName = "images"+ "/" +System.currentTimeMillis() + "-" + file.getOriginalFilename();
        s3Client.putObject(new PutObjectRequest(bucketName, fileName, tempFile));
        tempFile.delete();
        return s3Client.getUrl(bucketName, fileName).toString();
    }

    private File convertMultiPartToFile(MultipartFile file) throws IOException {
        File convFile = new File(file.getOriginalFilename());
        FileOutputStream fos = new FileOutputStream(convFile);
        fos.write(file.getBytes());
        fos.close();
        return convFile;
    }
}
