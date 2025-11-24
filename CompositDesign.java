
import java.util.*;
interface FileSystemItem{
    void ls(int ind);
    void openAll(int ind);
    int getSize();
    FileSystemItem cd(String target);
    String getName();
    boolean isFolder();
}
class File implements FileSystemItem{
    private String name;
    private int size;
    File(String name,int size){
        this.name=name;
        this.size=size;
    }
    public void ls(int ind){
        String space=" ".repeat(ind);
        System.out.println(space+name);
    }
    public void openAll(int ind){
        String space=" ".repeat(ind);
        System.out.println(space+name);
    }
    public int getSize(){
        return size;
    }
    public FileSystemItem cd(String target){
        return null;
    }
    public boolean isFolder(){
        return false;
    }
    public String getName(){
        return name;
    }
}
class Folder implements FileSystemItem{
    private String name;
    private List<FileSystemItem> children;

    Folder(String name){
        this.name=name;
        children=new ArrayList();
    }
    public void addItem(FileSystemItem item){
        children.add(item);
    }
     public void ls(int ind){
        String space = " ".repeat(ind);
        for(FileSystemItem f:children){
            if(f.isFolder()){
                System.out.println(space+"+ "+f.getName());
            }else{
                System.out.println(space+f.getName());
            }
        }
    }
    public void openAll(int ind){
        String space=" ".repeat(ind);
        System.out.println(space+"+ "+name);
        for(FileSystemItem child:children){
            child.openAll(ind+4);
        }
    }
    public int getSize(){
        int total = 0;
        for (FileSystemItem child : children) {
            total += child.getSize();
        }
        return total;
    }
    public FileSystemItem cd(String target){
        for(FileSystemItem child:children){
            if(child.isFolder() && child.getName()==target){
                return child;
            }
        }
        return null;
    }
    public boolean isFolder(){
        return true;
    }
    public String getName(){
        return name;
    }
    
}

class Main {
    public static void main(String[] args) {
       Folder root = new Folder("root"); 
       root.addItem(new File("file1.txt", 1));
        root.addItem(new File("file2.txt", 1));
        Folder docs = new Folder("docs");
        docs.addItem(new File("resume.pdf", 1));
        docs.addItem(new File("notes.txt", 1));
        root.addItem(docs);
        //root.ls(0);
        root.openAll(0);
        FileSystemItem pwd=root.cd("docs");
        if(pwd!=null){
            pwd.ls(0);
        }
    }
}
