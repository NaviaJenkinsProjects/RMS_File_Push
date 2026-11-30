package com.stepdefinition;

import java.awt.AWTException;
import java.awt.HeadlessException;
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
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.cucumber.java.en.When;

public class Files extends BaseClass {
	
	@When("User Save The Bhavcopy File and Share To Server")
	public void user_save_the_bhavcopy_file_and_share_to_server() throws AWTException, InterruptedException, UnsupportedFlavorException, IOException {
	   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Thread.sleep(3000);
		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File1");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(1000);
		
		 robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_C);
	        robot.keyRelease(KeyEvent.VK_C);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	        Thread.sleep(500);

	        // Read copied text from clipboard
	        String fileName = (String) Toolkit.getDefaultToolkit()
	                            .getSystemClipboard()
	                            .getData(DataFlavor.stringFlavor);
	        
	        try {
	        	
	        	if (fileName.equals("Bhavcopy.csv")) {
	        		
	        		
	        		 String purple = "\u001B[35m";
	     	        System.out.println(purple+"Captured file name: " + fileName);

	     		robot.keyPress(KeyEvent.VK_ENTER);
	     		robot.keyRelease(KeyEvent.VK_ENTER);
	     		Thread.sleep(1000);

	     		robot.keyPress(KeyEvent.VK_LEFT);
	     		robot.keyRelease(KeyEvent.VK_LEFT);
	     		Thread.sleep(1000);

	     		robot.keyPress(KeyEvent.VK_ENTER);
	     		robot.keyRelease(KeyEvent.VK_ENTER);
	     		Thread.sleep(1000);
					
				}
	        	
	        	else {
	        		
	        		Robot robot11 = new Robot();
	    			robot11.setAutoDelay(100);  // delay between keypress and release

	    			//String text1 = "BhavcopyMCX";
	    			Thread.sleep(2000);
	    			    String command21 = "Bhavcopy.csv";
	    	            StringSelection selection21 = new StringSelection(command21);
	    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

	    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

	    	            // 2. Press Ctrl + V (Paste)
	    	            robot11.keyPress(KeyEvent.VK_CONTROL);
	    	            robot11.keyPress(KeyEvent.VK_V);
	    	            robot11.keyRelease(KeyEvent.VK_V);
	    	            robot11.keyRelease(KeyEvent.VK_CONTROL);

	    	            Thread.sleep(2000); // Small delay

	    	            robot11.keyPress(KeyEvent.VK_ENTER);
	    	            robot11.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);

	    			robot11.keyPress(KeyEvent.VK_LEFT);
	    			robot11.keyRelease(KeyEvent.VK_LEFT);
	    			Thread.sleep(1000);

	    			robot11.keyPress(KeyEvent.VK_ENTER);
	    			robot11.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);
	        		
	        		
	        	}
				
			} catch (Exception e) {
				
				Robot robot11 = new Robot();
    			robot11.setAutoDelay(100);  // delay between keypress and release

    			//String text1 = "BhavcopyMCX";
    			Thread.sleep(2000);
    			    String command21 = "Bhavcopy.csv";
    	            StringSelection selection21 = new StringSelection(command21);
    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

    	            // 2. Press Ctrl + V (Paste)
    	            robot11.keyPress(KeyEvent.VK_CONTROL);
    	            robot11.keyPress(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_CONTROL);

    	            Thread.sleep(2000); // Small delay

    	            robot11.keyPress(KeyEvent.VK_ENTER);
    	            robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_LEFT);
    			robot11.keyRelease(KeyEvent.VK_LEFT);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_ENTER);
    			robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);
				
				
				
			}

	     
	        Thread.sleep(1000);

       WebElement element6 = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element6.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
            Robot robot1=new Robot();
			
            robot1.keyPress(KeyEvent.VK_WINDOWS);   
            robot1.keyPress(KeyEvent.VK_R);      

            Thread.sleep(500);
            robot1.keyRelease(KeyEvent.VK_R);
            robot1.keyRelease(KeyEvent.VK_WINDOWS);
			
            Thread.sleep(2000);
            
            
            robot1.keyPress(KeyEvent.VK_RIGHT);
            robot1.keyRelease(KeyEvent.VK_RIGHT);

            Thread.sleep(500);

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_A);

            Thread.sleep(500);
              
            robot1.keyRelease(KeyEvent.VK_A);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

             
            Thread.sleep(1000);

             
            robot1.keyPress(KeyEvent.VK_C);
            robot1.keyRelease(KeyEvent.VK_C);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_M);
            robot1.keyRelease(KeyEvent.VK_M);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_D);
            robot1.keyRelease(KeyEvent.VK_D);

            Thread.sleep(1000);

            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
            
            String command = "cd Downloads\\FTP-exe";
            StringSelection selection = new StringSelection(command);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            Thread.sleep(1000); 

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  
            
            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
            String command1 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"D:\\Project\\RMS\\MCX_Files\\File1\\Bhavcopy.csv\" /test/Bhavcopy.csv";
            StringSelection selection1 = new StringSelection(command1);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection1, null);

            Thread.sleep(1000);  

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(10000);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ALT);
            robot.keyPress(KeyEvent.VK_A);
            robot.keyRelease(KeyEvent.VK_A);
            robot.keyRelease(KeyEvent.VK_ALT);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(1000);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyRelease(KeyEvent.VK_C);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(1000); 
            
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents = clipboard.getContents(null);

            String name = ""; 

            if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                name = (String) contents.getTransferData(DataFlavor.stringFlavor);
            }


            Thread.sleep(2000);
            
            if (name.contains("Upload status: Fail")) {
            	
            	System.err.println("Upload status: Fail");
				
			}
            else if (name.contains("Upload status: Success")) {
            	
            	String b = "\u001B[34m";
				
            	System.out.println(b+"Upload status: Success");
            	
			} 
            
            else{
            	
            	getScreenshot("Bhavcopy");
            	Thread.sleep(2000);
            	
            }
            
            Thread.sleep(2000);
            String command2 = "Exit";
            StringSelection selection2 = new StringSelection(command2);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection2, null);

            Thread.sleep(1000);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000); 

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
			
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");

		}
	}
	@When("User Save The Margin File and Share To Server")
	public void user_save_the_margin_file_and_share_to_server() throws InterruptedException, AWTException, HeadlessException, UnsupportedFlavorException, IOException {
	   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		StringSelection s3 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File3");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s3, null);

		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_CONTROL);
		robot3.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		
		robot3.keyRelease(KeyEvent.VK_V);
		robot3.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot3.keyPress(KeyEvent.VK_ENTER);
		robot3.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(3000);

		
		Robot robot1 = new Robot();
		robot1.setAutoDelay(100);  

		
		 robot1.keyPress(KeyEvent.VK_CONTROL);
	        robot1.keyPress(KeyEvent.VK_C);
	        robot1.keyRelease(KeyEvent.VK_C);
	        robot1.keyRelease(KeyEvent.VK_CONTROL);
	        Thread.sleep(500);

	        Thread.sleep(1000);
	        String s = (String) Toolkit.getDefaultToolkit()
	                            .getSystemClipboard()
	                            .getData(DataFlavor.stringFlavor);
	        
	        String fileName = s.replaceAll("\\s*\\(\\d+\\)(?=\\.csv)", "");

	        	
	        	if (s.equals(fileName)) {
	        		
	        		Robot robot = new Robot();
	        		robot.setAutoDelay(100);
	        		
	        		 String purple = "\u001B[35m";
	     	        System.out.println(purple+"Captured file name: " + fileName);
	     	

	     		robot.keyPress(KeyEvent.VK_ENTER);
	     		robot.keyRelease(KeyEvent.VK_ENTER);
	     		Thread.sleep(1000);
	     		
	      			WebElement element = driver.findElement(By.xpath("//a[text()='Home']"));
	      			if (element.isDisplayed()) {
	      				
	      				element.click();
	      				
                       Robot robot11 = new Robot();
		    			
		    			robot11.keyPress(KeyEvent.VK_LEFT);
		    			robot11.keyRelease(KeyEvent.VK_LEFT);
		    			Thread.sleep(1000);

		    			robot11.keyPress(KeyEvent.VK_ENTER);
		    			robot11.keyRelease(KeyEvent.VK_ENTER);
		    			Thread.sleep(1000);
						
					}
	      			
	      			
	      	  		
	      	  		
				}
	        	
	        	else {
	        		
	        		Robot robot11 = new Robot();
	    			robot11.setAutoDelay(100);  // delay between keypress and release

	    			String purple = "\u001B[35m";
	      	        System.out.println(purple+"Captured file name: " + fileName);

	    			//String text1 = "BhavcopyMCX";
	    			Thread.sleep(2000);
	    			    //String command21 = "Bhavcopy.csv";
	    	            StringSelection selection21 = new StringSelection(fileName);
	    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

	    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

	    	            // 2. Press Ctrl + V (Paste)
	    	            robot11.keyPress(KeyEvent.VK_CONTROL);
	    	            robot11.keyPress(KeyEvent.VK_V);
	    	            robot11.keyRelease(KeyEvent.VK_V);
	    	            robot11.keyRelease(KeyEvent.VK_CONTROL);

	    	            Thread.sleep(2000); // Small delay

	    	            robot11.keyPress(KeyEvent.VK_ENTER);
	    	            robot11.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);

	    			robot11.keyPress(KeyEvent.VK_LEFT);
	    			robot11.keyRelease(KeyEvent.VK_LEFT);
	    			Thread.sleep(1000);

	    			robot11.keyPress(KeyEvent.VK_ENTER);
	    			robot11.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);
	        		
	        		
	        	}
				
//			} catch (Exception e) {
//				
//		
//				
//				
//				
//			}
	        
	  
		Thread.sleep(1000);

		
		WebElement element = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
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
          
			
		    String command11 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File3\\MarginDetailReport.csv\" /test/"+fileName+".csv";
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
            String command21 = "Exit";
            StringSelection selection21 = new StringSelection(command21);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

            Thread.sleep(1000);

            robot11.keyPress(KeyEvent.VK_CONTROL);
            robot11.keyPress(KeyEvent.VK_V);
            robot11.keyRelease(KeyEvent.VK_V);
            robot11.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000); 

            robot11.keyPress(KeyEvent.VK_ENTER);
            robot11.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
			
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");

		}
		
	}
	
	
	@When("User Save The MCXScrips File and Share To Server")
	public void user_save_the_mcx_scrips_file_and_share_to_server() throws InterruptedException, AWTException, IOException, UnsupportedFlavorException {
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		StringSelection s2 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File2");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(1000);

		robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        Thread.sleep(500);

        // Read copied text from clipboard
        String fileName = (String) Toolkit.getDefaultToolkit()
                            .getSystemClipboard()
                            .getData(DataFlavor.stringFlavor);
        
        try {
        	
        	if (fileName.equals("MCXScrips.bcp")) {
        		
        		
        		 String purple = "\u001B[35m";
     	        System.out.println(purple+"Captured file name: " + fileName);

     		robot.keyPress(KeyEvent.VK_ENTER);
     		robot.keyRelease(KeyEvent.VK_ENTER);
     		Thread.sleep(1000);

     		robot.keyPress(KeyEvent.VK_LEFT);
     		robot.keyRelease(KeyEvent.VK_LEFT);
     		Thread.sleep(1000);

     		robot.keyPress(KeyEvent.VK_ENTER);
     		robot.keyRelease(KeyEvent.VK_ENTER);
     		Thread.sleep(1000);
				
			}
        	
        	else {
        		
        		Robot robot11 = new Robot();
    			robot11.setAutoDelay(100);  // delay between keypress and release

    			//String text1 = "BhavcopyMCX";
    			Thread.sleep(2000);
    			    String command21 = "MCXScrips.bcp";
    	            StringSelection selection21 = new StringSelection(command21);
    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

    	            // 2. Press Ctrl + V (Paste)
    	            robot11.keyPress(KeyEvent.VK_CONTROL);
    	            robot11.keyPress(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_CONTROL);

    	            Thread.sleep(2000); // Small delay

    	            robot11.keyPress(KeyEvent.VK_ENTER);
    	            robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_LEFT);
    			robot11.keyRelease(KeyEvent.VK_LEFT);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_ENTER);
    			robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);
        		
        		
        	}
			
		} catch (Exception e) {
			
			Robot robot11 = new Robot();
			robot11.setAutoDelay(100);  // delay between keypress and release

			//String text1 = "BhavcopyMCX";
			Thread.sleep(2000);
			    String command21 = "MCXScrips.bcp";
	            StringSelection selection21 = new StringSelection(command21);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

	            // 2. Press Ctrl + V (Paste)
	            robot11.keyPress(KeyEvent.VK_CONTROL);
	            robot11.keyPress(KeyEvent.VK_V);
	            robot11.keyRelease(KeyEvent.VK_V);
	            robot11.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000); // Small delay

	            robot11.keyPress(KeyEvent.VK_ENTER);
	            robot11.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);

			robot11.keyPress(KeyEvent.VK_LEFT);
			robot11.keyRelease(KeyEvent.VK_LEFT);
			Thread.sleep(1000);

			robot11.keyPress(KeyEvent.VK_ENTER);
			robot11.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);
			
			
			
		}

     
		Thread.sleep(20000);

       WebElement element5 = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element5.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
            Robot robot1=new Robot();
			
            robot1.keyPress(KeyEvent.VK_WINDOWS);   
            robot1.keyPress(KeyEvent.VK_R);      

            Thread.sleep(500);
            robot1.keyRelease(KeyEvent.VK_R);
            robot1.keyRelease(KeyEvent.VK_WINDOWS);
			
            Thread.sleep(2000);
            
            
            robot1.keyPress(KeyEvent.VK_RIGHT);
            robot1.keyRelease(KeyEvent.VK_RIGHT);

            Thread.sleep(500);

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_A);

            Thread.sleep(500);
              
            robot1.keyRelease(KeyEvent.VK_A);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

             
            Thread.sleep(1000);

             
            robot1.keyPress(KeyEvent.VK_C);
            robot1.keyRelease(KeyEvent.VK_C);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_M);
            robot1.keyRelease(KeyEvent.VK_M);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_D);
            robot1.keyRelease(KeyEvent.VK_D);

            Thread.sleep(1000);

            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
            
            String command = "cd Downloads\\FTP-exe";
            StringSelection selection = new StringSelection(command);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            Thread.sleep(1000); 

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  
            
            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
            String command111 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File2\\MCXScrips.bcp\" /test/MCXScrips.bcp";
	            StringSelection selection111 = new StringSelection(command111);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection111, null);

	            Thread.sleep(1000);  

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000);  

	            robot1.keyPress(KeyEvent.VK_ENTER);
	            robot1.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(15000);
	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_ALT);
	            robot1.keyPress(KeyEvent.VK_A);
	            robot1.keyRelease(KeyEvent.VK_A);
	            robot1.keyRelease(KeyEvent.VK_ALT);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000);

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_C);
	            robot1.keyRelease(KeyEvent.VK_C);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000); 
	            
	            Clipboard clipboard11 = Toolkit.getDefaultToolkit().getSystemClipboard();
	            Transferable contents11 = clipboard11.getContents(null);

	            String name11 = ""; 

	            if (contents11 != null && contents11.isDataFlavorSupported(DataFlavor.stringFlavor)) {
	                name11 = (String) contents11.getTransferData(DataFlavor.stringFlavor);
	            }


	            Thread.sleep(2000);
	            
	            if (name11.contains("Upload status: Fail")) {
	            	
	            	System.err.println("Upload status: Fail");
					
				}
	            else if (name11.contains("Upload status: Success")) {
	            	
	            	String b = "\u001B[34m";
					
	            	System.out.println(b+"Upload status: Success");
	            	
				} 
	            
	            else{
	            	
	            	getScreenshot("MCXScrips");
	            	Thread.sleep(2000);
	            }
	            
	          Thread.sleep(2000);
	            String command211 = "Exit";
	            StringSelection selection211 = new StringSelection(command211);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection211, null);

	            Thread.sleep(1000);

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000); 

	            robot1.keyPress(KeyEvent.VK_ENTER);
	            robot1.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(2000);
			
			
			
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");
			
		}
		
		
	}
	@When("User Save The Bhavcopy_MCX File and Share To Server")
	public void user_save_the_bhavcopy_mcx_file_and_share_to_server() throws InterruptedException, AWTException, IOException, UnsupportedFlavorException {
		Thread.sleep(3000);
		StringSelection s41 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File4");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s41, null);

		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_CONTROL);
		robot4.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot4.keyRelease(KeyEvent.VK_V);
		robot4.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot4.keyPress(KeyEvent.VK_ENTER);
		robot4.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(3000);

		
		Robot robot11 = new Robot();
		robot11.setAutoDelay(100); 
		

            Thread.sleep(2000); // Small delay

            robot11.keyPress(KeyEvent.VK_CONTROL);
	        robot11.keyPress(KeyEvent.VK_C);
	        robot11.keyRelease(KeyEvent.VK_C);
	        robot11.keyRelease(KeyEvent.VK_CONTROL);
	        Thread.sleep(500);

	        // Read copied text from clipboard
	        String s = (String) Toolkit.getDefaultToolkit()
	                            .getSystemClipboard()
	                            .getData(DataFlavor.stringFlavor);

            Thread.sleep(1000);
	        
	       String fileName = s.replaceAll("\\s*\\(\\d+\\)(?=\\.csv)", "");

	       
	        
	        
          try {
	        	
	        	if (s.equals(fileName)) {
	        		
	        		Robot robot = new Robot();
	        		robot.setAutoDelay(100);
	        		
	        		 String purple = "\u001B[35m";
	     	        System.out.println(purple+"Captured file name: " + fileName);

	     		robot.keyPress(KeyEvent.VK_ENTER);
	     		robot.keyRelease(KeyEvent.VK_ENTER);
	     		Thread.sleep(1000);
	     		
				WebElement element = driver.findElement(By.xpath("//a[text()='Home']"));
      			if (element.isDisplayed()) {
      				
      				element.click();
      				
                   Robot robot111 = new Robot();
	    			
	    			robot111.keyPress(KeyEvent.VK_LEFT);
	    			robot111.keyRelease(KeyEvent.VK_LEFT);
	    			Thread.sleep(1000);

	    			robot111.keyPress(KeyEvent.VK_ENTER);
	    			robot111.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);
					
				}
      			

					
				}
	        	
	        	else {
	        		
	        		Robot robots = new Robot();
	    			robots.setAutoDelay(100);  // delay between keypress and release

	    			String purple = "\u001B[35m";
	      	        System.out.println(purple+"Captured file name: " + fileName);

	    			//String text1 = "BhavcopyMCX";
	    			Thread.sleep(2000);
	    			    //String command21 = "Bhavcopy.csv";
	    	            StringSelection selection21 = new StringSelection(fileName);
	    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

	    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

	    	            // 2. Press Ctrl + V (Paste)
	    	            robots.keyPress(KeyEvent.VK_CONTROL);
	    	            robots.keyPress(KeyEvent.VK_V);
	    	            robots.keyRelease(KeyEvent.VK_V);
	    	            robots.keyRelease(KeyEvent.VK_CONTROL);

	    	            Thread.sleep(2000); // Small delay

	    	            robots.keyPress(KeyEvent.VK_ENTER);
	    	            robots.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);

	    			robots.keyPress(KeyEvent.VK_LEFT);
	    			robots.keyRelease(KeyEvent.VK_LEFT);
	    			Thread.sleep(1000);

	    			robots.keyPress(KeyEvent.VK_ENTER);
	    			robots.keyRelease(KeyEvent.VK_ENTER);
	    			Thread.sleep(1000);
	        		
	        		
	        	}
				
			} catch (Exception e) {
				
				Robot robot111 = new Robot();
 			robot111.setAutoDelay(100);  // delay between keypress and release

 			//String text1 = "BhavcopyMCX";
 			Thread.sleep(2000);
 			    //String command21 = "Bhavcopy.csv";
 	            StringSelection selection21 = new StringSelection(fileName);
 	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

 	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

 	            // 2. Press Ctrl + V (Paste)
 	            robot111.keyPress(KeyEvent.VK_CONTROL);
 	            robot111.keyPress(KeyEvent.VK_V);
 	            robot111.keyRelease(KeyEvent.VK_V);
 	            robot111.keyRelease(KeyEvent.VK_CONTROL);

 	            Thread.sleep(2000); // Small delay

 	            robot111.keyPress(KeyEvent.VK_ENTER);
 	            robot111.keyRelease(KeyEvent.VK_ENTER);
 			Thread.sleep(1000);

 			robot111.keyPress(KeyEvent.VK_LEFT);
 			robot111.keyRelease(KeyEvent.VK_LEFT);
 			Thread.sleep(1000);

 			robot111.keyPress(KeyEvent.VK_ENTER);
 			robot111.keyRelease(KeyEvent.VK_ENTER);
 			Thread.sleep(1000);
				
				
				
			}

		Thread.sleep(1000);

    WebElement element1 = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element1.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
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
			
			 String command1111 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"D:\\Project\\RMS\\MCX_Files\\File4\\BhavcopyMCX.csv\" /test/"+fileName+"";
	            StringSelection selection1111 = new StringSelection(command1111);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection1111, null);

	            Thread.sleep(1000);  
	            Robot robot = new Robot();
	            robot.keyPress(KeyEvent.VK_CONTROL);
	            robot.keyPress(KeyEvent.VK_V);
	            robot.keyRelease(KeyEvent.VK_V);
	            robot.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000);  

	            robot.keyPress(KeyEvent.VK_ENTER);
	            robot.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(10000);
	            robot.keyPress(KeyEvent.VK_CONTROL);
	            robot.keyPress(KeyEvent.VK_ALT);
	            robot.keyPress(KeyEvent.VK_A);
	            robot.keyRelease(KeyEvent.VK_A);
	            robot.keyRelease(KeyEvent.VK_ALT);
	            robot.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000);

	            robot.keyPress(KeyEvent.VK_CONTROL);
	            robot.keyPress(KeyEvent.VK_C);
	            robot.keyRelease(KeyEvent.VK_C);
	            robot.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000); 
	            
	            Clipboard clipboard3 = Toolkit.getDefaultToolkit().getSystemClipboard();
	            Transferable contents111 = clipboard3.getContents(null);

	            String name111 = ""; 

	            if (contents111 != null && contents111.isDataFlavorSupported(DataFlavor.stringFlavor)) {
	                name111 = (String) contents111.getTransferData(DataFlavor.stringFlavor);
	            }


	            Thread.sleep(2000);
	            
	            if (name111.contains("Upload status: Fail")) {
	            	
	            	System.err.println("Upload status: Fail");
					
				}
	            else if (name111.contains("Upload status: Success")) {
	            	
	            	String b = "\u001B[34m";
					
	            	System.out.println(b+"Upload status: Success");
	            	
				} 
	            
	            else{
	            	
	            	getScreenshot("Bhavcopy_MCX");
	            	Thread.sleep(2000);
	            }
	            Thread.sleep(2000);
	            String command2111 = "Exit";
	            StringSelection selection2111 = new StringSelection(command2111);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection2111, null);

	            Thread.sleep(1000);

	            robot.keyPress(KeyEvent.VK_CONTROL);
	            robot.keyPress(KeyEvent.VK_V);
	            robot.keyRelease(KeyEvent.VK_V);
	            robot.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000); 

	            robot.keyPress(KeyEvent.VK_ENTER);
	            robot.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(2000);
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");

		}

		
	}
	@When("User Save The MCX_ProductMaster File and Share To Server")
	public void user_save_the_mcx_product_master_file_and_share_to_server() throws InterruptedException, AWTException, IOException, UnsupportedFlavorException {
	   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		StringSelection s6 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File6");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s6, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(1000);

		robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        Thread.sleep(500);

        // Read copied text from clipboard
        String fileName = (String) Toolkit.getDefaultToolkit()
                            .getSystemClipboard()
                            .getData(DataFlavor.stringFlavor);
        
        try {
        	
        	if (fileName.equals("MCX_ProductMaster.csv")) {
        		
        		
        		 String purple = "\u001B[35m";
     	        System.out.println(purple+"Captured file name: " + fileName);

     		robot.keyPress(KeyEvent.VK_ENTER);
     		robot.keyRelease(KeyEvent.VK_ENTER);
     		Thread.sleep(1000);

     		robot.keyPress(KeyEvent.VK_LEFT);
     		robot.keyRelease(KeyEvent.VK_LEFT);
     		Thread.sleep(1000);

     		robot.keyPress(KeyEvent.VK_ENTER);
     		robot.keyRelease(KeyEvent.VK_ENTER);
     		Thread.sleep(1000);
     		
     		
				
			}
        	
        	else {
        		
        		Robot robot11 = new Robot();
    			robot11.setAutoDelay(100);  // delay between keypress and release

    			//String text1 = "BhavcopyMCX";
    			Thread.sleep(2000);
    			    String command21 = "MCX_ProductMaster.csv";
    	            StringSelection selection21 = new StringSelection(command21);
    	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

    	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

    	            // 2. Press Ctrl + V (Paste)
    	            robot11.keyPress(KeyEvent.VK_CONTROL);
    	            robot11.keyPress(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_V);
    	            robot11.keyRelease(KeyEvent.VK_CONTROL);

    	            Thread.sleep(2000); // Small delay

    	            robot11.keyPress(KeyEvent.VK_ENTER);
    	            robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_LEFT);
    			robot11.keyRelease(KeyEvent.VK_LEFT);
    			Thread.sleep(1000);

    			robot11.keyPress(KeyEvent.VK_ENTER);
    			robot11.keyRelease(KeyEvent.VK_ENTER);
    			Thread.sleep(1000);
        		
        		
        	}
			
		} catch (Exception e) {
			
			Robot robot11 = new Robot();
			robot11.setAutoDelay(100);  // delay between keypress and release

			//String text1 = "BhavcopyMCX";
			Thread.sleep(2000);
			    String command21 = "MCX_ProductMaster.csv";
	            StringSelection selection21 = new StringSelection(command21);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

	            // 2. Press Ctrl + V (Paste)
	            robot11.keyPress(KeyEvent.VK_CONTROL);
	            robot11.keyPress(KeyEvent.VK_V);
	            robot11.keyRelease(KeyEvent.VK_V);
	            robot11.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000); // Small delay

	            robot11.keyPress(KeyEvent.VK_ENTER);
	            robot11.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);

			robot11.keyPress(KeyEvent.VK_LEFT);
			robot11.keyRelease(KeyEvent.VK_LEFT);
			Thread.sleep(1000);

			robot11.keyPress(KeyEvent.VK_ENTER);
			robot11.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);
			
			
			
		}
		Thread.sleep(15000);

     WebElement element3 = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element3.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
            Robot robot1=new Robot();
			
            robot1.keyPress(KeyEvent.VK_WINDOWS);   
            robot1.keyPress(KeyEvent.VK_R);      

            Thread.sleep(500);
            robot1.keyRelease(KeyEvent.VK_R);
            robot1.keyRelease(KeyEvent.VK_WINDOWS);
			
            Thread.sleep(2000);
            
            
            robot1.keyPress(KeyEvent.VK_RIGHT);
            robot1.keyRelease(KeyEvent.VK_RIGHT);

            Thread.sleep(500);

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_A);

            Thread.sleep(500);
              
            robot1.keyRelease(KeyEvent.VK_A);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

             
            Thread.sleep(1000);

             
            robot1.keyPress(KeyEvent.VK_C);
            robot1.keyRelease(KeyEvent.VK_C);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_M);
            robot1.keyRelease(KeyEvent.VK_M);
            Thread.sleep(500);
            robot1.keyPress(KeyEvent.VK_D);
            robot1.keyRelease(KeyEvent.VK_D);

            Thread.sleep(1000);

            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
            
            String command = "cd Downloads\\FTP-exe";
            StringSelection selection = new StringSelection(command);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            Thread.sleep(1000); 

            robot1.keyPress(KeyEvent.VK_CONTROL);
            robot1.keyPress(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_V);
            robot1.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  
            
            robot1.keyPress(KeyEvent.VK_ENTER);
            robot1.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
            
            String command11111 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"D:\\Project\\RMS\\MCX_Files\\File6\\MCX_ProductMaster.csv\" /test/MCX_ProductMaster.csv";
	            StringSelection selection11111 = new StringSelection(command11111);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection11111, null);

	            Thread.sleep(1000);  

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000);  

	            robot1.keyPress(KeyEvent.VK_ENTER);
	            robot1.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(10000);
	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_ALT);
	            robot1.keyPress(KeyEvent.VK_A);
	            robot1.keyRelease(KeyEvent.VK_A);
	            robot1.keyRelease(KeyEvent.VK_ALT);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000);

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_C);
	            robot1.keyRelease(KeyEvent.VK_C);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(1000); 
	            
	            Clipboard clipboard31 = Toolkit.getDefaultToolkit().getSystemClipboard();
	            Transferable contents1111 = clipboard31.getContents(null);

	            String name1111 = ""; 

	            if (contents1111 != null && contents1111.isDataFlavorSupported(DataFlavor.stringFlavor)) {
	                name1111 = (String) contents1111.getTransferData(DataFlavor.stringFlavor);
	            }


	            Thread.sleep(2000);
	            
	            if (name1111.contains("Upload status: Fail")) {
	            	
	            	System.err.println("Upload status: Fail");
					
				}
	            else if (name1111.contains("Upload status: Success")) {
	            	
	            	String b = "\u001B[34m";
					
	            	System.out.println(b+"Upload status: Success");
	            	
				} 
	            
	            else{
	            	
	            	getScreenshot("MCX_ProductMaster");
	            	Thread.sleep(2000);
	            }
	          Thread.sleep(2000);
	            String command21111 = "Exit";
	            StringSelection selection21111 = new StringSelection(command21111);
	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21111, null);

	            Thread.sleep(1000);

	            robot1.keyPress(KeyEvent.VK_CONTROL);
	            robot1.keyPress(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_V);
	            robot1.keyRelease(KeyEvent.VK_CONTROL);

	            Thread.sleep(2000); 

	            robot1.keyPress(KeyEvent.VK_ENTER);
	            robot1.keyRelease(KeyEvent.VK_ENTER);
	            
	            Thread.sleep(2000);
            
            
			
			
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");
			
		}

		
		
		
	}
	@When("User Save The MCXRPF File and Share To Server")
	public void user_save_the_mcxrpf_file_and_share_to_server() throws InterruptedException, AWTException, IOException, UnsupportedFlavorException {
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		StringSelection s5 = new StringSelection("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\MCX_Files\\File5");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s5, null);

		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_CONTROL);
		robot5.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot5.keyRelease(KeyEvent.VK_V);
		robot5.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot5.keyPress(KeyEvent.VK_ENTER);
		robot5.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(3000);

		
		Robot robot1 = new Robot();
		robot1.setAutoDelay(100);  // delay between keypress and release

		

        Thread.sleep(2000); // Small delay

        robot1.keyPress(KeyEvent.VK_CONTROL);
        robot1.keyPress(KeyEvent.VK_C);
        robot1.keyRelease(KeyEvent.VK_C);
        robot1.keyRelease(KeyEvent.VK_CONTROL);
        Thread.sleep(500);

        // Read copied text from clipboard
        String s = (String) Toolkit.getDefaultToolkit()
                            .getSystemClipboard()
                            .getData(DataFlavor.stringFlavor);

        Thread.sleep(1000);
        
    String fileName = s.replaceAll("\\s*\\(\\d+\\)(?=\\.spn)", "");

     //System.out.println("Original: " + s);
     //System.out.println("Updated : " + fileName);
     
     
      try {
     	
     	if (s.equals(fileName)) {
     		
     		Robot robot = new Robot();
     		robot.setAutoDelay(100);
     		
     		 String purple = "\u001B[35m";
  	        System.out.println(purple+"Captured file name: " + fileName);

  		robot.keyPress(KeyEvent.VK_ENTER);
  		robot.keyRelease(KeyEvent.VK_ENTER);
  		Thread.sleep(1000);
		WebElement element = driver.findElement(By.xpath("//a[text()='Home']"));
		
			if (element.isDisplayed()) {
				
				element.click();
				
           Robot robot11 = new Robot();
			
			robot11.keyPress(KeyEvent.VK_LEFT);
			robot11.keyRelease(KeyEvent.VK_LEFT);
			Thread.sleep(1000);

			robot11.keyPress(KeyEvent.VK_ENTER);
			robot11.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);
			
		}
			
  		
  		
  		
			}
     	
     	else {
     		
     		Robot robot11 = new Robot();
 			robot11.setAutoDelay(100);  // delay between keypress and release

 			//String text1 = "BhavcopyMCX";
 			Thread.sleep(2000);
 			String purple = "\u001B[35m";
  	        System.out.println(purple+"Captured file name: " + fileName);

 			    //String command21 = "Bhavcopy.csv";
 	            StringSelection selection21 = new StringSelection(fileName);
 	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection21, null);

 	            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready

 	            // 2. Press Ctrl + V (Paste)
 	            robot11.keyPress(KeyEvent.VK_CONTROL);
 	            robot11.keyPress(KeyEvent.VK_V);
 	            robot11.keyRelease(KeyEvent.VK_V);
 	            robot11.keyRelease(KeyEvent.VK_CONTROL);

 	            Thread.sleep(2000); // Small delay

 	            robot11.keyPress(KeyEvent.VK_ENTER);
 	            robot11.keyRelease(KeyEvent.VK_ENTER);
 			Thread.sleep(1000);

 			robot11.keyPress(KeyEvent.VK_LEFT);
 			robot11.keyRelease(KeyEvent.VK_LEFT);
 			Thread.sleep(1000);

 			robot11.keyPress(KeyEvent.VK_ENTER);
 			robot11.keyRelease(KeyEvent.VK_ENTER);
 			Thread.sleep(1000);
     		
     		
     	}
			
		} catch (Exception e) {
			
			
			
		}
	Thread.sleep(15000);

      WebElement element2 = driver.findElement(By.xpath("//div[@id='container']"));
		
		if (element2.isDisplayed()) {
			String g = "\u001B[35m";
			System.out.println(g+"The File is successfully Downloading");
			
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
            Robot robot=new Robot();
			
            robot.keyPress(KeyEvent.VK_WINDOWS);   
            robot.keyPress(KeyEvent.VK_R);      

            Thread.sleep(500);
            robot.keyRelease(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
			
            Thread.sleep(2000);
            
            
            robot.keyPress(KeyEvent.VK_RIGHT);
            robot.keyRelease(KeyEvent.VK_RIGHT);

            Thread.sleep(500);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_A);

            Thread.sleep(500);
              
            robot.keyRelease(KeyEvent.VK_A);
            robot.keyRelease(KeyEvent.VK_CONTROL);

             
            Thread.sleep(1000);

             
            robot.keyPress(KeyEvent.VK_C);
            robot.keyRelease(KeyEvent.VK_C);
            Thread.sleep(500);
            robot.keyPress(KeyEvent.VK_M);
            robot.keyRelease(KeyEvent.VK_M);
            Thread.sleep(500);
            robot.keyPress(KeyEvent.VK_D);
            robot.keyRelease(KeyEvent.VK_D);

            Thread.sleep(1000);

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
            
            String command = "cd Downloads\\FTP-exe";
            StringSelection selection = new StringSelection(command);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            Thread.sleep(1000); 

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  
            
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
            String command111111 = "FTP-Test.exe \"103.217.66.206\" 65500 navia Navia@#6754 \"D:\\Project\\RMS\\MCX_Files\\File5\\MCXRPF.spn\" /test/"+fileName+".spn";
            StringSelection selection111111 = new StringSelection(command111111);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection111111, null);

            Thread.sleep(1000);  

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000);  

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(15000);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ALT);
            robot.keyPress(KeyEvent.VK_A);
            robot.keyRelease(KeyEvent.VK_A);
            robot.keyRelease(KeyEvent.VK_ALT);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(1000);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyRelease(KeyEvent.VK_C);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(1000); 
            
            Clipboard clipboard311 = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents11111 = clipboard311.getContents(null);

            String name11111 = ""; 

            if (contents11111 != null && contents11111.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                name11111 = (String) contents11111.getTransferData(DataFlavor.stringFlavor);
            }


            Thread.sleep(2000);
            
            if (name11111.contains("Upload status: Fail")) {
            	
            	System.err.println("Upload status: Fail");
				
			}
            else if (name11111.contains("Upload status: Success")) {
            	
            	String b = "\u001B[34m";
				
            	System.out.println(b+"Upload status: Success");
            	
			} 
            
            else{
            	
            	getScreenshot("MCXRPF");
            	Thread.sleep(2000);
            }
            Thread.sleep(2000);
            String command211111 = "Exit";
            StringSelection selection211111 = new StringSelection(command211111);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection211111, null);

            Thread.sleep(1000);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            Thread.sleep(2000); 

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            
            Thread.sleep(2000);
			
			
			
			
		} else {
			
			driver.close();
			System.err.println("File Not Download and Server Push");
			
		}
		
		
		
		
	}
	
	
	
	
	
	
	

}
