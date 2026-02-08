import java.lang.Character;
import java.util.Scanner;

import javax.xml.crypto.Data;

public class BurhanQuest {
    // Opening & Closing Banner, silakan manfaatkan variabel ini untuk menampilkan banner di awal dan di akhir program
    private static final String OPENING_BANNER = 
                "   _      _      _      _      _      _      _      _      _      _      _      _      _   \r\n" + //
                " _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_ \r\n" + //
                "(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)\r\n" + //
                " (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_) \r\n" + //
                "   _                                                                                   _   \r\n" + //
                " _( )_    _   ____             _                    ___                  _     _     _( )_ \r\n" + //
                "(_ o _)  | | | __ ) _   _ _ __| |__   __ _ _ __    / _ \\ _   _  ___  ___| |_  | |   (_ o _)\r\n" + //
                " (_,_)   | | |  _ \\| | | | '__| '_ \\ / _` | '_ \\  | | | | | | |/ _ \\/ __| __| | |    (_,_) \r\n" + //
                "   _     | | | |_) | |_| | |  | | | | (_| | | | | | |_| | |_| |  __/\\__ \\ |_  | |      _   \r\n" + //
                " _( )_   | | |____/ \\__,_|_|  |_| |_|\\__,_|_| |_|  \\__\\_\\\\__,_|\\___||___/\\__| | |    _( )_ \r\n" + //
                "(_ o _)  |_|                                                                  |_|   (_ o _)\r\n" + //
                " (_,_)                                                                               (_,_) \r\n" + //
                "   _      _      _      _      _      _      _      _      _      _      _      _      _   \r\n" + //
                " _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_ \r\n" + //
                "(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)\r\n" + //
                " (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_) ";
    private static final String CLOSING_BANNER = 
                "   _      _      _      _      _      _      _      _   \r\n" + //
                " _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_ \r\n" + //
                "(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)\r\n" + //
                " (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_) \r\n" + //
                "   _                                                _   \r\n" + //
                " _( )_    ____             ____             _     _( )_ \r\n" + //
                "(_ o _)  | __ ) _   _ _ __| __ ) _   _  ___| |   (_ o _)\r\n" + //
                " (_,_)   |  _ \\| | | | '__|  _ \\| | | |/ _ \\ |    (_,_) \r\n" + //
                "   _     | |_) | |_| | |  | |_) | |_| |  __/_|      _   \r\n" + //
                " _( )_   |____/ \\__,_|_|  |____/ \\__, |\\___(_)    _( )_ \r\n" + //
                "(_ o _)                          |___/           (_ o _)\r\n" + //
                " (_,_)                                            (_,_) \r\n" + //
                "   _      _      _      _      _      _      _      _   \r\n" + //
                " _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_ \r\n" + //
                "(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)\r\n" + //
                " (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_) ";
    private static final String STUDENT_NAME = "William Jesiel";
    private static final String STUDENT_ID = "2506637155";


    // Penanda atribut, silakan manfaatkan variabel ini untuk menandai atribut di dalam data
    // Atribut yang sama
    private static final char NAME_IDENTIFIER = '!';
    private static final char STATUS_IDENTIFIER = '@';
    private static final char EXP_IDENTIFIER = '#';

    // Atribut khusus quest
    private static int questId = 1;
    private static final char REWARD_IDENTIFIER = '$';
    private static final char DESC_IDENTIFIER = '%';
    private static final char DIFFICULTY_IDENTIFIER = '^';

    // Atribut khusus pengembara
    private static int travelerId = 1;
    private static final char LEVEL_IDENTIFIER = '$';

    private static final int MAX_EXP = 1_310_720_000;

    // Scanner untuk input, silakan manfaatkan variabel ini untuk mengambil input dari user
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        // TODO: Tampilkan banner
        System.out.println(OPENING_BANNER);
        System.out.println("Selamat datang di BurhanQuest!");
        System.out.println("Dibuat oleh: " + STUDENT_NAME + " - " + STUDENT_ID);
        System.out.println("Mari kita mulai dengan membuat sejumlah data quest dan pengembara.");

        // TODO: Seeding data quest dan pengembara
        int questCount = 0, travelerCount = 0;
        boolean invalidInput = true;

        // TODO: Input banyak quest dan pengembara
        while (invalidInput) {
            System.out.print("Silakan masukkan banyak quest yang ingin didaftarkan: ");
            String questCountInput = input.nextLine();


            // Validasi input hanya memiliki digit
            for(int i = 0; i < questCountInput.length(); i++){
                if (Character.isDigit(questCountInput.charAt(i)) == false){
                    questCountInput = "-1";
                    break;
                }
            }

            // Validasi input tidak kosong
            if(questCountInput.equals("")){
                questCountInput = "-1";
            }

            questCount = Integer.parseInt(questCountInput);

            // Validasi input jumlah quest adalah bilangan non-negatif
            if (questCount >= 0){
                invalidInput = false;
            }
            else{
                System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
            }
        }

        
        // TODO: Input jumlah pengembara
        invalidInput = true;
        while (invalidInput) {
            System.out.print("Silakan masukkan banyak pengembara yang ingin didaftarkan: ");
            String travelerCountInput = input.nextLine();
            
            // Validasi input hanya memiliki digit
            for(int i = 0; i < travelerCountInput.length(); i++){
                if (Character.isDigit(travelerCountInput.charAt(i)) == false){
                    travelerCountInput = "-1";
                    break;
                }
            }

            // Validasi input tidak kosong
            if(travelerCountInput.equals("")){
                travelerCountInput = "-1";
            }

            travelerCount = Integer.parseInt(travelerCountInput);

            // Validasi input jumlah quest adalah bilangan non-negatif
            if (travelerCount >= 0){
                invalidInput = false;
            }
            else{
                System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
            }
        }

        System.out.println();

        String questData = "";
        System.out.println("Mulai memasukkan data quest.");

        // Input data quest sebanyak quest yang diminta
        for (int i = 1; i <= questCount; i++) {
            String questDataInput = "";
            invalidInput = true;
            while (invalidInput){
              
                questDataInput = "";
                System.out.println("Quest " + i);

                // Memberikan sebuah quest id unique untuk setiap quest
                questDataInput += questId + "" + NAME_IDENTIFIER;

                // Meminta User untuk memasukkan nama quest
                System.out.println("Masukkan nama quest: ");
                questDataInput += input.nextLine().trim() + DESC_IDENTIFIER;

                // Meminta User untuk memasukkan deskripsi quest
                System.out.println("Masukkan deskripsi quest: ");
                questDataInput += input.nextLine().trim() + REWARD_IDENTIFIER;

                // Meminta User untuk memasukkan reward quest
                System.out.println("Masukkan reward quest berupa bilangan bulat nonnegatif: ");
                questDataInput += input.nextLine().trim() + EXP_IDENTIFIER;

                // Meminta User untuk memasukkan bonus xp
                System.out.println("Masukkan bonus xp quest berupa bilangan bulat nonnegatif");
                questDataInput += input.nextLine().trim() + DIFFICULTY_IDENTIFIER;

                // Meminta User untuk memasukkan tingkat kesulitan
                System.out.println("Masukkan tingkat kesulitan quest (opsi: mudah, menengah, sulit): ");
                questDataInput += input.nextLine().toLowerCase().trim() + STATUS_IDENTIFIER;

                // Memberikan secara otomatis status quest sebagai Tersedia
                questDataInput += "Tersedia";

                // Proses Validasi quest data input
                invalidInput = false;
                String errorMessage = "Input tidak valid! Data yang perlu diperbaiki:";

                // Validate nama quest - Alphanumeric 
                for (int j = questDataInput.indexOf(NAME_IDENTIFIER) + 1; j < questDataInput.indexOf(DESC_IDENTIFIER); j++){
                    if (!Character.isLetterOrDigit(questDataInput.charAt(j)) && questDataInput.charAt(j) != ' '){
                        invalidInput = true;
                        errorMessage += " [Nama Quest] ";
                        break;
                    }
                }

                // Validate deskripsi quest - Alphanumeric
                for (int j = questDataInput.indexOf(DESC_IDENTIFIER) + 1; j < questDataInput.indexOf(REWARD_IDENTIFIER); j++){
                    if (!Character.isLetterOrDigit(questDataInput.charAt(j)) && questDataInput.charAt(j) != ' '){
                        invalidInput = true;
                        errorMessage += " [Deskripsi Quest] ";
                        break;
                    }
                }
        
                // Validate reward quest
                String rewardInput = "";
                int reward = 0;

                
                // Make sure it contains only digits
                for (int j = questDataInput.indexOf(REWARD_IDENTIFIER) + 1; j < questDataInput.indexOf(EXP_IDENTIFIER); j++){
                    if (!Character.isDigit(questDataInput.charAt(j))){
                        rewardInput = "-1";
                        break;
                    }
                    else{
                        rewardInput += questDataInput.charAt(j);
                    }
                }

                // Make rewardInput is not empty
                if (rewardInput.equals("")){
                    rewardInput = "-1";
                }

                // Make Sure nonnegatif
                reward = Integer.parseInt(rewardInput);
                if (reward < 0){
                    invalidInput = true;
                    errorMessage += " [Reward Quest] ";
                }
                
                // Validate bonus xp quest
                String bonusXPInput = "";
                int bonusXP = 0;
                // Make Sure it contains only digits
                for (int j = questDataInput.indexOf(EXP_IDENTIFIER) + 1; j < questDataInput.indexOf(DIFFICULTY_IDENTIFIER); j++){
                    if (!Character.isDigit(questDataInput.charAt(j))){
                        bonusXPInput = "-1";
                        break;
                    }
                    else{
                        bonusXPInput += questDataInput.charAt(j);
                    }
                }

                // Make rewardInput is not empty
                if (bonusXPInput.equals("")){
                    bonusXPInput = "-1";
                }

                // Make Sure nonnegatif
                bonusXP = Integer.parseInt(bonusXPInput);
                if (bonusXP < 0){
                    invalidInput = true;
                    errorMessage += " [Bonus XP Quest] ";
                }

                // Validate tingkat kesulitan quest
                String kesulitanInput = questDataInput.substring(questDataInput.indexOf(DIFFICULTY_IDENTIFIER) + 1, questDataInput.indexOf(STATUS_IDENTIFIER));
                if (!kesulitanInput.equals("mudah") && !kesulitanInput.equals("menengah") && !kesulitanInput.equals("sulit")){
                    invalidInput = true;
                    errorMessage += " [Tingkat Kesulitan Quest] ";
                }

                // Display error message
                if (invalidInput){
                    System.out.println("\n" + errorMessage);
                }
            }
            
            // Menambahkan quest yang sudah divalidasi ke quest
            questData += questDataInput + "\n";
            questId++;
            System.out.println();
        }
        System.out.println();

        String travelerData = "";
        System.out.println("Mulai memasukkan data pengembara.");
        // TODO: Input data pengembara sebanyak pengembara yang diminta
        for (int i = 1; i <= travelerCount; i++) {
            String travelerDataInput = "";
            invalidInput = true;
            int level = -1;
            while(invalidInput){
                travelerDataInput = "";
                System.out.println("Pengembara " + i);

                // Memberikan sebuah pengembara id unique untuk setiap pengembara
                travelerDataInput += "" + travelerId + NAME_IDENTIFIER;

                // Meminta User untuk memasukkan nama pengembara
                System.out.println("Masukkan nama pengembara: ");
                travelerDataInput += input.nextLine().trim() + LEVEL_IDENTIFIER;

                // Meminta User untuk memasukkan level pengembara
                System.out.println("Masukkan level pengembara berupa bilangan bulat [1, 20]: ");
                travelerDataInput += input.nextLine().trim() + EXP_IDENTIFIER;

                // Proses Validasi quest data input
                invalidInput = false;
                String errorMessage = "Input tidak valid! Data yang perlu diperbaiki:";

                // Validate nama pengembara - Alphanumeric 
                for (int j = travelerDataInput.indexOf(NAME_IDENTIFIER) + 1; j < travelerDataInput.indexOf(LEVEL_IDENTIFIER); j++){
                    if (!Character.isLetterOrDigit(travelerDataInput.charAt(j)) && travelerDataInput.charAt(j) != ' '){
                        invalidInput = true;
                        errorMessage += " [Nama Pengembara] ";
                        break;
                    }
                }
        
                // Validate level pengembara
                String levelInput = "";
                level = -1;
                
                // Make sure it contains only digits
                for (int j = travelerDataInput.indexOf(LEVEL_IDENTIFIER) + 1; j < travelerDataInput.indexOf(EXP_IDENTIFIER); j++){
                    if (!Character.isDigit(travelerDataInput.charAt(j))){
                        levelInput = "-1";
                        break;
                    }
                    else{
                        levelInput += travelerDataInput.charAt(j);
                    }
                }

                //  Validate Input level tidak kosong
                if (levelInput.equals("")){
                    levelInput = "-1";
                }

                // Validate level [1, 20]
                level = Integer.parseInt(levelInput);
                if (level < 1 || level > 20){
                    invalidInput = true;
                    errorMessage += " [Level Pengembara] ";
                }

                // Display error message
                if (invalidInput){
                    System.out.println("\n" + errorMessage);
                }
            }
            // Mengkalkulasi exp pengembara berdasarkan level
            travelerDataInput += (long)Math.pow(5000*2, level-2) + "" + STATUS_IDENTIFIER;
 
            // Memberikan status kosong untuk setiap pengembara
            travelerDataInput += "Kosong";
            
            // Menambahkan data traveller yang sudah divalidasi
            travelerData += travelerDataInput + "\n";
            travelerId++;
        }
        System.out.println("Data berhasil dimasukkan.");
        System.out.println();

        boolean running = true;
        // TODO: Loop menu utama
        while (running) {
            System.out.println("Menu:");
            System.out.println("1. Lihat daftar quest");
            System.out.println("2. Lihat daftar pengembara");
            System.out.println("3. Tambah quest");
            System.out.println("4. Tambah pengembara");
            System.out.println("5. Menjalankan quest");
            System.out.println("6. Menyelesaikan quest");
            System.out.println("7. Filter daftar quest");
            System.out.println("8. Filter daftar pengembara");
            System.out.println("9.Tampilkan daftar quest terurut");
            System.out.println("10.Tampilkan daftar pengembara terurut");
            System.out.println("11. Keluar");
            System.out.print("Masukkan pilihan: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    // TODO: Tampilkan daftar quest
                    Scanner questScanner = new Scanner(questData);
                    while(questScanner.hasNextLine()){
                        String questInfo = questScanner.nextLine();

                        System.out.println("ID : " + questInfo.substring(0, questInfo.indexOf(NAME_IDENTIFIER)));
                        System.out.println("Nama : " + questInfo.substring(questInfo.indexOf(NAME_IDENTIFIER) + 1, questInfo.indexOf(DESC_IDENTIFIER)));
                        System.out.println("Deskripsi : " + questInfo.substring(questInfo.indexOf(DESC_IDENTIFIER) + 1, questInfo.indexOf(REWARD_IDENTIFIER)));
                        System.out.println("Reward : " + questInfo.substring(questInfo.indexOf(REWARD_IDENTIFIER) + 1, questInfo.indexOf(EXP_IDENTIFIER)));
                        System.out.println("XP :" + questInfo.substring(questInfo.indexOf(EXP_IDENTIFIER) + 1, questInfo.indexOf(DIFFICULTY_IDENTIFIER)));
                        System.out.print("Kesulitan : " + questInfo.substring(questInfo.indexOf(DIFFICULTY_IDENTIFIER) + 1, questInfo.indexOf(STATUS_IDENTIFIER)));
                        
                        // Print emoji berdasarkan quest difficulty
                        if (questInfo.substring(questInfo.indexOf(DIFFICULTY_IDENTIFIER) + 1, questInfo.indexOf(STATUS_IDENTIFIER)).equals("mudah")){
                            System.out.println("\u2605");
                        }
                        else if (questInfo.substring(questInfo.indexOf(DIFFICULTY_IDENTIFIER) + 1, questInfo.indexOf(STATUS_IDENTIFIER)).equals("mudah")){
                            System.out.println("\u2605\u2605");
                        }
                        else{
                            System.out.println("\u2605\u2605\u2605");
                        }

                        System.out.print("Status : " + questInfo.substring(questInfo.indexOf(STATUS_IDENTIFIER) + 1));

                        // Print emoji berdasarkan quest status
                        if (questInfo.substring(questInfo.indexOf(STATUS_IDENTIFIER)).equals("tersedia")){
                            System.out.println("\ud83d\udfe2");
                        }
                        else if (questInfo.substring(questInfo.indexOf(STATUS_IDENTIFIER)).equals("tersedia")){
                            System.out.println("\u231b");
                        }
                        else{
                            System.out.println("\ud83c\udfc6");
                        }
                        System.out.println();
                    }
                    questScanner.close();
                    break;
                case "2":
                    Scanner travelerScanner = new Scanner(travelerData);
                    while(travelerScanner.hasNextLine()){
                        String travelerInfo = travelerScanner.nextLine();
                        

                        System.out.println("ID : " + travelerInfo.substring(0, travelerInfo.indexOf(NAME_IDENTIFIER)));
                        System.out.println("Name : " + travelerInfo.substring(travelerInfo.indexOf(NAME_IDENTIFIER) + 1, travelerInfo.indexOf(LEVEL_IDENTIFIER)));
                        System.out.println("Level : " + travelerInfo.substring(travelerInfo.indexOf(LEVEL_IDENTIFIER) + 1, travelerInfo.indexOf(EXP_IDENTIFIER)));
                        System.out.println("EXP : " + travelerInfo.substring(travelerInfo.indexOf(EXP_IDENTIFIER) + 1, travelerInfo.indexOf(STATUS_IDENTIFIER)));
                        System.out.print("Status: " + travelerInfo.substring(travelerInfo.indexOf(STATUS_IDENTIFIER) + 1));

                        // Print emoji berdasarkan status traveler
                        if (travelerInfo.substring(travelerInfo.indexOf(STATUS_IDENTIFIER) + 1).equals("kosong")){
                            System.out.println("\u2705");
                        }
                        else{
                            System.out.println("\u724c");
                        }
                        System.out.println();
                    }
                   
                    break;
                case "3":
                    invalidInput = true;
                    while (invalidInput) {
                        System.out.print("Silakan masukkan banyak quest yang ingin ditambahkan: ");
                        String questCountInput = input.nextLine();


                        // Validasi input hanya memiliki digit
                        for(int i = 0; i < questCountInput.length(); i++){
                            if (Character.isDigit(questCountInput.charAt(i)) == false){
                                questCountInput = "-1";
                                break;
                            }
                        }

                        // Validasi input tidak kosong
                        if(questCountInput.equals("")){
                            questCountInput = "-1";
                        }

                        questCount = Integer.parseInt(questCountInput);

                        // Validasi input jumlah quest adalah bilangan non-negatif
                        if (questCount >= 0){
                            invalidInput = false;
                        }
                        else{
                            System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
                        }

                        System.out.println();

                        System.out.println("Mulai memasukkan data quest.");

                        // Input data quest sebanyak quest yang diminta
                        for (int i = 1; i <= questCount; i++) {
                            String questDataInput = "";
                            invalidInput = true;
                            while (invalidInput){
                                // Data Quest akan disimpan dalam bentuk [id]+[name]-[desc]~[reward]#[xp]&[kesulitan]$[status]
                                questDataInput = "";
                                System.out.println("Quest " + i);

                                // Memberikan sebuah quest id unique untuk setiap quest
                                questDataInput += questId + "" + NAME_IDENTIFIER;

                                // Meminta User untuk memasukkan nama quest
                                System.out.println("Masukkan nama quest: ");
                                questDataInput += input.nextLine().trim() + DESC_IDENTIFIER;

                                // Meminta User untuk memasukkan deskripsi quest
                                System.out.println("Masukkan deskripsi quest: ");
                                questDataInput += input.nextLine().trim() + REWARD_IDENTIFIER;

                                // Meminta User untuk memasukkan reward quest
                                System.out.println("Masukkan reward quest berupa bilangan bulat nonnegatif: ");
                                questDataInput += input.nextLine().trim() + EXP_IDENTIFIER;

                                // Meminta User untuk memasukkan bonus xp
                                System.out.println("Masukkan bonus xp quest berupa bilangan bulat nonnegatif");
                                questDataInput += input.nextLine().trim() + DIFFICULTY_IDENTIFIER;

                                // Meminta User untuk memasukkan tingkat kesulitan
                                System.out.println("Masukkan tingkat kesulitan quest (opsi: mudah, menengah, sulit): ");
                                questDataInput += input.nextLine().toLowerCase().trim() + STATUS_IDENTIFIER;

                                // Memberikan secara otomatis status quest sebagai Tersedia
                                questDataInput += "Tersedia";

                                // Proses Validasi quest data input
                                invalidInput = false;
                                String errorMessage = "Input tidak valid! Data yang perlu diperbaiki:";

                                // Validate nama quest - Alphanumeric 
                                for (int j = questDataInput.indexOf(NAME_IDENTIFIER) + 1; j < questDataInput.indexOf(DESC_IDENTIFIER); j++){
                                    if (!Character.isLetterOrDigit(questDataInput.charAt(j)) && questDataInput.charAt(j) != ' '){
                                        invalidInput = true;
                                        errorMessage += " [Nama Quest] ";
                                        break;
                                    }
                                }

                                // Validate deskripsi quest - Alphanumeric
                                for (int j = questDataInput.indexOf(DESC_IDENTIFIER) + 1; j < questDataInput.indexOf(REWARD_IDENTIFIER); j++){
                                    if (!Character.isLetterOrDigit(questDataInput.charAt(j)) && questDataInput.charAt(j) != ' '){
                                        invalidInput = true;
                                        errorMessage += " [Deskripsi Quest] ";
                                        break;
                                    }
                                }
                        
                                // Validate reward quest
                                String rewardInput = "";
                                int reward = 0;

                                
                                // Make sure it contains only digits
                                for (int j = questDataInput.indexOf(REWARD_IDENTIFIER) + 1; j < questDataInput.indexOf(EXP_IDENTIFIER); j++){
                                    if (!Character.isDigit(questDataInput.charAt(j))){
                                        rewardInput = "-1";
                                        break;
                                    }
                                    else{
                                        rewardInput += questDataInput.charAt(j);
                                    }
                                }

                                // Make rewardInput is not empty
                                if (rewardInput.equals("")){
                                    rewardInput = "-1";
                                }

                                // Make Sure nonnegatif
                                reward = Integer.parseInt(rewardInput);
                                if (reward < 0){
                                    invalidInput = true;
                                    errorMessage += " [Reward Quest] ";
                                }
                                
                                // Validate bonus xp quest
                                String bonusXPInput = "";
                                int bonusXP = 0;
                                // Make Sure it contains only digits
                                for (int j = questDataInput.indexOf(EXP_IDENTIFIER) + 1; j < questDataInput.indexOf(DIFFICULTY_IDENTIFIER); j++){
                                    if (!Character.isDigit(questDataInput.charAt(j))){
                                        bonusXPInput = "-1";
                                        break;
                                    }
                                    else{
                                        bonusXPInput += questDataInput.charAt(j);
                                    }
                                }

                                // Make rewardInput is not empty
                                if (bonusXPInput.equals("")){
                                    bonusXPInput = "-1";
                                }

                                // Make Sure nonnegatif
                                bonusXP = Integer.parseInt(bonusXPInput);
                                if (bonusXP < 0){
                                    invalidInput = true;
                                    errorMessage += " [Bonus XP Quest] ";
                                }

                                // Validate tingkat kesulitan quest
                                String kesulitanInput = questDataInput.substring(questDataInput.indexOf(DIFFICULTY_IDENTIFIER) + 1, questDataInput.indexOf(STATUS_IDENTIFIER));
                                if (!kesulitanInput.equals("mudah") && !kesulitanInput.equals("menengah") && !kesulitanInput.equals("sulit")){
                                    invalidInput = true;
                                    errorMessage += " [Tingkat Kesulitan Quest] ";
                                }

                                // Display error message
                                if (invalidInput){
                                    System.out.println("\n" + errorMessage);
                                }
                            }
                            
                            // Menambahkan quest yang sudah divalidasi ke quest
                            questData += questDataInput + "\n";
                            questId++;
                            System.out.println();
                        }
                        System.out.println();
                    }
                    break;
                case "4":
                    invalidInput = true;
                    while (invalidInput) {
                        System.out.print("Silakan masukkan banyak pengembara yang ingin ditambahkan: ");
                        String travelerCountInput = input.nextLine();
                        
                        // Validasi input hanya memiliki digit
                        for(int i = 0; i < travelerCountInput.length(); i++){
                            if (Character.isDigit(travelerCountInput.charAt(i)) == false){
                                travelerCountInput = "-1";
                                break;
                            }
                        }

                        // Validasi input tidak kosong
                        if(travelerCountInput.equals("")){
                            travelerCountInput = "-1";
                        }

                        travelerCount = Integer.parseInt(travelerCountInput);

                        // Validasi input jumlah quest adalah bilangan non-negatif
                        if (travelerCount >= 0){
                            invalidInput = false;
                        }
                        else{
                            System.out.println("Input tidak valid. Harap masukkan bilangan bulat nonnegatif.");
                        }
                    }
    
                    for (int i = 1; i <= travelerCount; i++) {
                        String travelerDataInput = "";
                        invalidInput = true;
                        int level = -1;
                        while(invalidInput){
                            travelerDataInput = "";
                            System.out.println("Pengembara " + i);

                            // Memberikan sebuah pengembara id unique untuk setiap pengembara
                            travelerDataInput += "" + travelerId + NAME_IDENTIFIER;

                            // Meminta User untuk memasukkan nama pengembara
                            System.out.println("Masukkan nama pengembara: ");
                            travelerDataInput += input.nextLine().trim() + LEVEL_IDENTIFIER;

                            // Meminta User untuk memasukkan level pengembara
                            System.out.println("Masukkan level pengembara berupa bilangan bulat [1, 20]: ");
                            travelerDataInput += input.nextLine().trim() + EXP_IDENTIFIER;

                            // Proses Validasi quest data input
                            invalidInput = false;
                            String errorMessage = "Input tidak valid! Data yang perlu diperbaiki:";

                            // Validate nama pengembara - Alphanumeric 
                            for (int j = travelerDataInput.indexOf(NAME_IDENTIFIER) + 1; j < travelerDataInput.indexOf(LEVEL_IDENTIFIER); j++){
                                if (!Character.isLetterOrDigit(travelerDataInput.charAt(j)) && travelerDataInput.charAt(j) != ' '){
                                    invalidInput = true;
                                    errorMessage += " [Nama Pengembara] ";
                                    break;
                                }
                            }
                    
                            // Validate level pengembara
                            String levelInput = "";
                            level = -1;
                            
                            // Make sure it contains only digits
                            for (int j = travelerDataInput.indexOf(LEVEL_IDENTIFIER) + 1; j < travelerDataInput.indexOf(EXP_IDENTIFIER); j++){
                                if (!Character.isDigit(travelerDataInput.charAt(j))){
                                    levelInput = "-1";
                                    break;
                                }
                                else{
                                    levelInput += travelerDataInput.charAt(j);
                                }
                            }

                            //  Validate Input level tidak kosong
                            if (levelInput.equals("")){
                                levelInput = "-1";
                            }

                            // Validate level [1, 20]
                            level = Integer.parseInt(levelInput);
                            if (level < 1 || level > 20){
                                invalidInput = true;
                                errorMessage += " [Level Pengembara] ";
                            }

                            // Display error message
                            if (invalidInput){
                                System.out.println("\n" + errorMessage);
                            }
                        }
                        // Mengkalkulasi exp pengembara berdasarkan level
                        travelerDataInput += (long)Math.pow(5000*2, level-2) + "" + STATUS_IDENTIFIER;
            
                        // Memberikan status kosong untuk setiap pengembara
                        travelerDataInput += "Kosong";
                        
                        // Menambahkan data traveller yang sudah divalidasi
                        travelerData += travelerDataInput + "\n";
                        travelerId++;
                    }
                    break;
                case "5":
                    // TODO: Menjalankan quest
                    System.out.println("Belum diimplementasikan");
                    break;
                case "6":
                    // TODO: Menyelesaikan quest
                    System.out.println("Belum diimplementasikan");
                    break;
                case "7":
                    // TODO: Filter daftar quest
                    System.out.println("Belum diimplementasikan");
                    break;
                case "8":
                    // TODO: Filter daftar pengembara
                    System.out.println("Belum diimplementasikan");
                    break;
                case "9":
                    // TODO: Tampilkan daftar quest terurut
                    System.out.println("Belum diimplementasikan");
                    break;
                case "10":
                    // TODO: Tampilkan daftar pengembara terurut
                    System.out.println("Belum diimplementasikan");
                    break;
                case "11":
                    // TODO: Exit
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                    break;
            }
        }

        // Display Closing Banner
        System.out.println(CLOSING_BANNER);
        System.out.println("Sampai Jumpa!");
    }
}
