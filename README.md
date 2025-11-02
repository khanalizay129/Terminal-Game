# FIT2099 Assignment (Semester 2, 2025)
```                                    
https://docs.google.com/spreadsheets/d/1QeIrs60r04ocL7hMCL5p5wt8gAlJTs3yMtIXbMakmVE/edit?usp=sharing
         
REQ 5 documentation for API key and testing
--------------------------------------------------------------------------------
TO GET APIKEY

1. Go to https://aistudio.google.com/api-keys (may have to sign in to google)

2. In the top right section, there is a button called "Create API key", click it

3. You can name it anyhting you want, Under the "Choose your imported project", click it

4. Select "Default Gemini Project"
    4a (if opiton is not available)
        - Select "Import project"
        - Click the search bar and "Default Gemini Project" will pop up
        - Click on import
        - go to 4b
    
4b. Select Create key, and you will be brought back to the API keys page

5. Under the "Key" column in the API Keys page click on the key
    (its highlighted in blue and underlined)
    
6. A mini window will pop up, at the bottom right of the window, select "Copy key"

7. Open code in Intellij

8. At the top left section of Intellij, select ☰

9. Select Run > Edit Configurations (a mini window will pop up)

10. Look for "Environment Variables", at the end of the line there is a ☰
    (edit configuration variable)
    
11. A small window will popup, at the top left click "+" Add

12. Under the column "Name", paste this "GOOGLE_API_KEY" (without "")

13. Under the column "Value", paste your key you copied earlier from aistudio
    - if not copied please refer back to step 1   
    
14. Click "Ok" to close mini window, then "Apply" then "Ok" to close big window

15. Now click on run and the code should run perfectly fine.

TO TEST CODE
1. Download test folder (already part of the project folder)
2. Open MonologueBehaviourTest file
3. Press Run and it the test will start running and testing.

Thank you for your time and patience.
--------------------------------------------------------------------------------
                                         
`7MMF'     A     `7MF'`7MMF'`7MN.   `7MF'MMP""MM""YMM `7MM"""YMM  `7MM"""Mq.  
  `MA     ,MA     ,V    MM    MMN.    M  P'   MM   `7   MM    `7    MM   `MM. 
   VM:   ,VVM:   ,V     MM    M YMb   M       MM        MM   d      MM   ,M9  
    MM.  M' MM.  M'     MM    M  `MN. M       MM        MMmmMM      MMmmdM9   
    `MM A'  `MM A'      MM    M   `MM.M       MM        MM   Y  ,   MM  YM.   
     :MM;    :MM;       MM    M     YMM       MM        MM     ,M   MM   `Mb. 
      VF      VF      .JMML..JML.    YM     .JMML.    .JMMmmmmMMM .JMML. .JMM.
```