package behavioral.strategy.example03_compression;

public class SevenzCompressor implements CompressionMethod{
    @Override
    public void compress(String fileName) {
        System.out.println("Compressing" + fileName + " using 7z");

    }
}
