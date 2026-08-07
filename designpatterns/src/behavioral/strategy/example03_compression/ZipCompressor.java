package behavioral.strategy.example03_compression;

public class ZipCompressor implements CompressionMethod{
    @Override
    public void compress(String fileName) {
        System.out.println("Compressing" + fileName + " using Zip");
    }
}
