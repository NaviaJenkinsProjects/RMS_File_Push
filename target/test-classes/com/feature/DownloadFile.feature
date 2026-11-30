Feature: MCX Login Page

Scenario: User Login to MCX

Given User Launch The Url
When User Send The "45345" Login ID 
And User Send The "Navia@321" Password
And User Click The Login button




When User Navigate Home Page 
And User Mouse Over and Click the "Common" Folder
And User Mouse Over and Click the "Daily Margin" Folder
And User Mouse Over and Click the Year Folder
And User Mouse Over and Click the Month Folder
And User Download the "Margin Detail Report" Current Date File
And User Save The Margin File and Share To Server
Then Next Page Shown











#And User Share The File "Bhavcopy" To Server
#And User Save The "Bhavcopy" File Location

#And User Save The "Margin" File Location
#And User Share The File "Margin" To Server

#And User Save The "MCXScrips" File Location
#And User Share The File "MCXScrips" To Server

#And User Save The "Bhavcopy_MCX" File Location
#And User Share The File "Bhavcopy_MCX" To Server

#And User Save The "MCX_ProductMaster" File Location
#And User Share The File "MCX_ProductMaster" To Server

#And User Save The "MCXRPF" File Location
#And User Share The File "MCXRPF" To Server





