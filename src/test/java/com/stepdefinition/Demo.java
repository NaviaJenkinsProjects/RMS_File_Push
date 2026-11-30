package com.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

public class Demo {
	
	public static void main(String[] args) throws InterruptedException, AWTException, UnsupportedFlavorException, IOException {
		
		String g = "\u001B[35m";
		System.out.println(g+"The File is successfully Downloading");
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
        Robot robot7=new Robot();
		
        robot7.keyPress(KeyEvent.VK_WINDOWS);   
        robot7.keyPress(KeyEvent.VK_R);      

        Thread.sleep(500);
        robot7.keyRelease(KeyEvent.VK_R);
        robot7.keyRelease(KeyEvent.VK_WINDOWS);
		
        Thread.sleep(2000);
        
        
        robot7.keyPress(KeyEvent.VK_RIGHT);
        robot7.keyRelease(KeyEvent.VK_RIGHT);

        Thread.sleep(500);

        robot7.keyPress(KeyEvent.VK_CONTROL);
        robot7.keyPress(KeyEvent.VK_A);

        Thread.sleep(500);
          
        robot7.keyRelease(KeyEvent.VK_A);
        robot7.keyRelease(KeyEvent.VK_CONTROL);

         
        Thread.sleep(1000);

         
        robot7.keyPress(KeyEvent.VK_C);
        robot7.keyRelease(KeyEvent.VK_C);
        Thread.sleep(500);
        robot7.keyPress(KeyEvent.VK_M);
        robot7.keyRelease(KeyEvent.VK_M);
        Thread.sleep(500);
        robot7.keyPress(KeyEvent.VK_D);
        robot7.keyRelease(KeyEvent.VK_D);

        Thread.sleep(1000);

        robot7.keyPress(KeyEvent.VK_ENTER);
        robot7.keyRelease(KeyEvent.VK_ENTER);
        
        Thread.sleep(2000);
        
        String command = "cd Downloads\\FTP-exe";
        StringSelection selection = new StringSelection(command);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Thread.sleep(1000); 

        robot7.keyPress(KeyEvent.VK_CONTROL);
        robot7.keyPress(KeyEvent.VK_V);
        robot7.keyRelease(KeyEvent.VK_V);
        robot7.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(2000);  
        
        robot7.keyPress(KeyEvent.VK_ENTER);
        
        robot7.keyRelease(KeyEvent.VK_ENTER);
        
        Thread.sleep(2000);
      
		
	    String command11 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File3\\Margin Detail Report 20251104.csv\" /test/Margin Detail Report 20251104.csv";
        StringSelection selection11 = new StringSelection(command11);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection11, null);

        Thread.sleep(1000);  
        Robot robot11 = new Robot();
        robot11.keyPress(KeyEvent.VK_CONTROL);
        robot11.keyPress(KeyEvent.VK_V);
        robot11.keyRelease(KeyEvent.VK_V);
        robot11.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(2000);  

        robot11.keyPress(KeyEvent.VK_ENTER);
        robot11.keyRelease(KeyEvent.VK_ENTER);
        
        Thread.sleep(10000);
        robot11.keyPress(KeyEvent.VK_CONTROL);
        robot11.keyPress(KeyEvent.VK_ALT);
        robot11.keyPress(KeyEvent.VK_A);
        robot11.keyRelease(KeyEvent.VK_A);
        robot11.keyRelease(KeyEvent.VK_ALT);
        robot11.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(1000);

        robot11.keyPress(KeyEvent.VK_CONTROL);
        robot11.keyPress(KeyEvent.VK_C);
        robot11.keyRelease(KeyEvent.VK_C);
        robot11.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(1000); 
        
        Clipboard clipboard1 = Toolkit.getDefaultToolkit().getSystemClipboard();
        Transferable contents1 = clipboard1.getContents(null);

        String name1 = ""; 

        if (contents1 != null && contents1.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            name1 = (String) contents1.getTransferData(DataFlavor.stringFlavor);
        }


        Thread.sleep(2000);
        
        if (name1.contains("Upload status: Fail")) {
        	
        	System.err.println("Upload status: Fail");
			
		}
        else if (name1.contains("Upload status: Success")) {
        	
        	String b = "\u001B[34m";
			
        	System.out.println(b+"Upload status: Success");
        	
		} 
        
        else{
        	
        	getScreenshot("Margin");
        	Thread.sleep(2000);
        }
        Thread.sleep(2000);
//        String command21 = "Exit";
//        StringSelection selection21 = new StringSelection(command21);
//        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);
//
//        Thread.sleep(1000);
//
//        robot11.keyPress(KeyEvent.VK_CONTROL);
//        robot11.keyPress(KeyEvent.VK_V);
//        robot11.keyRelease(KeyEvent.VK_V);
//        robot11.keyRelease(KeyEvent.VK_CONTROL);
//
//        Thread.sleep(2000); 
//
//        robot11.keyPress(KeyEvent.VK_ENTER);
//        robot11.keyRelease(KeyEvent.VK_ENTER);
//        
//        Thread.sleep(2000);
		
	}

	private static void getScreenshot(String string) {
		// TODO Auto-generated method stub
		
	}

}
