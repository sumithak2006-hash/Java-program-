// Thread class for downloading files
class DownloadTask extends Thread {

    String fileName;

    DownloadTask(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(fileName + " downloading... " + (i * 20) + "%");
                Thread.sleep(500); // simulate download time
            }
            System.out.println(fileName + " download completed.");
        } catch (InterruptedException e) {
            System.out.println(fileName + " interrupted.");
        }
    }
}

// Main class
public class DownloadManager {
    public static void main(String[] args) {

        DownloadTask fileA = new DownloadTask("File A");
        DownloadTask fileB = new DownloadTask("File B");
        DownloadTask fileC = new DownloadTask("File C");

        fileA.start();
        fileB.start();
        fileC.start();
    }
}