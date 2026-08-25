import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
class FileMon{
    private String fileName;
    private String filePath;
    private long fileSize;
    private long lastModified;
    public FileMon(String fileName, String filePath, long fileSize, long lastModified) {
        this.fileName = fileName;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.lastModified = lastModified;
    }
    public String getFileName() {
        return fileName;
    }
    public String getFilePath() {
        return filePath;
    }
    public long getFileSize() {
        return fileSize;
    }
    public long getLastModified() {
        return lastModified;
    }
}
public class FileMonitor {
    public static void main(String[] args){
        System.out.println("Choose a file to monitor: ");
        Scanner input = new Scanner(System.in);
        String folderPath = input.nextLine();
        File folder = new File(folderPath);
        if(!folder.exists()){
            System.out.println("Folder does not exist.");
            return;
        }
        else{
            System.out.println("Folder found");
        }
        File[] files = folder.listFiles();
        for(int i=0 ; i<files.length;i++){
            File file = files[i];
            String fileName = file.getName();
            String filePath = file.getAbsolutePath();
            long fileSize = file.length();
            long lastModified = file.lastModified();
            System.out.println("FileName: " + fileName + " FilePath: " + filePath + " FileSize: " + fileSize + " LastModified: " + lastModified);
        }
        HashMap<String,FileMon> filemap = FileMaps(files);
        System.out.println("Do u want to scan one more time? (y/n)");   
        Scanner in = new Scanner(System.in);
        String c = in.next();
        if(c.equalsIgnoreCase("y")){
            if(!folder.exists()){
            System.out.println("Folder does not exist.");
            return;
            }
            else{
                File[] files2 = folder.listFiles();
                HashSet<String> f1 = new HashSet<>();
                HashSet<String> f2 = new HashSet<>();
                for(int i=0 ; i<files.length;i++){
                    f1.add(files[i].getName());
                }
                for(int i=0 ; i<files2.length;i++){
                    f2.add(files2[i].getName());
                }
                //case 1 files are diff
                if(!f1.equals(f2)){
                    if(f1.size() > f2.size()){
                        f1.removeAll(f2);
                        System.out.println("Files deleted: "+ f1);
                    }
                    else if(f1.size() < f2.size()){
                        f2.removeAll(f1);
                        System.out.println("Files added: "+ f2);
                    }
                    else{
                        HashSet<String> deleted = new HashSet<>(f1);
                        HashSet<String> added = new HashSet<>(f2);
                        deleted.removeAll(f2);
                        added.removeAll(f1);
                        System.out.println("Files deleted: "+ deleted);
                        System.out.println("Files added: "+ added);   
                    }
                }
                //case 2 files are same but modified
                else{
                HashMap<String, FileMon> filemap2 = FileMaps(files2);
                    for(String ff : filemap2.keySet()){
                        if(filemap.containsKey(ff)){
                        FileMon f11 = filemap.get(ff);
                        FileMon f22 = filemap2.get(ff);
                            if(f11.getFileSize() != f22.getFileSize() || f11.getLastModified() != f22.getLastModified()){
                                System.out.println("File modified: " + ff);
                            }
                        }
                    }
                }
            }
        }
        else{
            System.out.println("Thank u !!");
            return;
        }
    }
    public static HashMap<String , FileMon> FileMaps(File[] files){
            HashMap<String , FileMon> res = new HashMap<>();
            for(int i=0; i<files.length ; i++){
                File file = files[i];
                String fileName = file.getName();
                String filePath = file.getAbsolutePath();
                long fileSize = file.length();
                long lastModified = file.lastModified();
                FileMon filemon = new FileMon(fileName, filePath, fileSize, lastModified);
                res.put(fileName, filemon);
            }
            return res;
        }
}
