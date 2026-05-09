package com.experiment.demo.service;

import com.experiment.demo.Entity.Person;
import com.experiment.demo.repo.PersonRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

@Service
@AllArgsConstructor
public class FileProcessor {

    private PersonRepo personRepo;

    public void importCsv(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {

                if (isFirstLine) {
                    String[] header={"age","gender","daily_social_media_hours"};

                    String[] data = line.split(",");

                    for(int i=0;i<header.length;i++){
                        if(!data[i].equalsIgnoreCase(header[i])){
                            throw new RuntimeException("Wrong Header");
                        }
                    }

                    isFirstLine = false;
                    continue;
                }

                String[] data = line.split(",");

                Person person=new Person();
                person.setAge(Integer.parseInt(data[0]));
                person.setGender(data[1]);
                person.setDaily_social_media_hours(Double.parseDouble(data[2]));

                personRepo.save(person);
            }

//WE WILL MAKE FUNCTIONS AND THOSE WILL VALIDATE AND ONE COMMAN ROW VALIDATOR FUNCTION WHICH WILL
//USE ALL VALIDATOR FUNCTIONS AND RETURN BOOLEAN AND IF ANY ROW FAIL THEN THROW ERROR WITH LINE NUMBER

        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



}
