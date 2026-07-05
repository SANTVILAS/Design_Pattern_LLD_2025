package Design13_Structural_Proxy_Design_Pattern;


interface Image{
    void display();

}

class RealImage implements Image{

    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

/*    Notice

    Loading happens inside constructor.

    This is expensive.*/



    @Override
    public void display() {
        System.out.println("Displaying image: "+fileName);

    }

    private void loadFromDisk() {
        System.out.println("Loading image: " + fileName);
    }

}

class ProxyImage implements Image {

    private String fileName;
    private RealImage realImage;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {

        if(realImage == null){
            realImage = new RealImage(fileName);
        }

        realImage.display();
    }


}




public class Test {

    public static void main(String[] args) {

        Image image = new ProxyImage("photo.png");

        System.out.println("Object created");

        image.display();

        System.out.println();

        image.display();
    }
}

/*

Notice

First call

Loading image
Displaying image

Second call

Displaying image

Image isn't loaded again.*/


/*
Client

   |
           | display()
V

        ProxyImage

   |
realImage == null ?

        |
Yes
   |
Create RealImage

   |
Load Image

   |
Display Image

-----------------------

Second Call

Client
   |
display()
   |
Proxy
   |
realImage exists

   |
Display Image*/
