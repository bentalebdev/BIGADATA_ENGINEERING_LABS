package edu.ismagi.hadoop;
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        Configuration conf = new Configuration();

        try (FileSystem fs = FileSystem.get(conf)) {
            Path filepath = new Path("/user/root/input/purchases.txt");

            if (!fs.exists(filepath)) {
                System.out.println("File does not exist");
                System.exit(1);
            }

            FileStatus infos = fs.getFileStatus(filepath);

            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + infos.getLen() + " bytes");
            System.out.println("File Owner: " + infos.getOwner());
            System.out.println("File Permission: " + infos.getPermission());
            System.out.println("File Replication: " + infos.getReplication());
            System.out.println("File Block Size: " + infos.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(infos, 0, infos.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            // Rename file
            Path newFilePath = new Path("/user/root/input/achats.txt");
            if (fs.rename(filepath, newFilePath)) {
                System.out.println("File renamed successfully to " + newFilePath.getName());
            } else {
                System.out.println("File rename failed");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
