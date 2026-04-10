package com.example.projectfile.Akash;

import com.example.projectfile.AppendableObjectOutputStream;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Utils {

    public static String autoGenerateID() {
        Random random = new Random();
        int number = 1000 + random.nextInt(9000);
        return String.valueOf(number);
    }

    // security manager
    public static ArrayList<SecurityManager> readSecurityManager() {
        ArrayList<SecurityManager> securityManagerArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("SecurityManager.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            SecurityManager securityManager;
            try{
                while(true){
                    securityManager = (SecurityManager) ois.readObject();
                    securityManagerArrayList.add(securityManager) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityManagerArrayList ;
    }

    public static void writeSecurityManager(SecurityManager securityManager) {
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("SecurityManager.bin");
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
//                oos = new ObjectOutputStream(fos) ;
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(securityManager);
            System.out.println(securityManager);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if(oos != null) oos.close();
            } catch (IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    // security
    public static ArrayList<String> readSecurityID() {
        ArrayList<String> securityArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("Security.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            Security security;
            try{
                while(true){
                    security = (Security) ois.readObject();
                    securityArrayList.add(security.getId()) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityArrayList ;
    }

    public static ArrayList<Security> readSecurity() {
        ArrayList<Security> securityArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("Security.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            Security security;
            try{
                while(true){
                    security = (Security) ois.readObject();
                    securityArrayList.add(security) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityArrayList ;
    }

    public static void writeSecurity(Security security) {
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("Security.bin");
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
//                oos = new ObjectOutputStream(fos) ;
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(security);
            System.out.println(security);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if(oos != null) oos.close();
            } catch (IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    // Security zones
    public static ArrayList<String> readSecurityZoneID() {
        ArrayList<String> securityZoneArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("SecurityZone.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            SecurityZone securityZone;
            try{
                while(true){
                    securityZone = (SecurityZone) ois.readObject();
                    securityZoneArrayList.add(securityZone.getId()) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityZoneArrayList ;
    }

    public static ArrayList<SecurityZone> readSecurityZone() {
        ArrayList<SecurityZone> securityZoneArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("SecurityZone.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            SecurityZone securityZone;
            try{
                while(true){
                    securityZone = (SecurityZone) ois.readObject();
                    securityZoneArrayList.add(securityZone) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityZoneArrayList ;
    }

    public static void writeSecurityZone(SecurityZone securityZone) {
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("SecurityZone.bin");
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
//                oos = new ObjectOutputStream(fos) ;
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(securityZone);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if(oos != null) oos.close();
            } catch (IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    // assign Security
    public static ArrayList<AssignSecurity> readAssignSecurity() {
        ArrayList<AssignSecurity> assignSecurityArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("AssignSecurity.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            AssignSecurity assignSecurity;
            try{
                while(true){
                    assignSecurity = (AssignSecurity) ois.readObject();
                    assignSecurityArrayList.add(assignSecurity) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return assignSecurityArrayList ;
    }

    public static void writeAssignSecurity(AssignSecurity newAssign) {
        File f = new File("AssignSecurity.bin");
        ArrayList<AssignSecurity> list = new ArrayList<>();

        // 1. Read existing data if the file exists
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                while (true) {
                    try {
                        list.add((AssignSecurity) ois.readObject());
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                System.out.println("Read error during update: " + e.getMessage());
            }
        }

        // 2. Check if ID exists and update or add
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getSecurityID().equals(newAssign.getSecurityID())) {
                list.set(i, newAssign); // Replace existing
                found = true;
                break;
            }
        }

        if (!found) {
            list.add(newAssign); // Add as new if ID wasn't found
        }

        // 3. Overwrite the file with the updated list
        // Note: We use 'false' in FileOutputStream to overwrite the file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f, false))) {
            for (AssignSecurity as : list) {
                oos.writeObject(as);
            }
        } catch (IOException e) {
            System.out.println("Write error during update: " + e.getMessage());
        }
    }

    // rules & regulations
    public static ArrayList<RulesRegulations> readRulesRegulations() {
        ArrayList<RulesRegulations> rulesRegulationsArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("RulesRegulations.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            RulesRegulations rulesRegulations;
            try{
                while(true){
                    rulesRegulations = (RulesRegulations) ois.readObject();
                    rulesRegulationsArrayList.add(rulesRegulations) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return rulesRegulationsArrayList ;
    }

    public static void writeRulesRegulations(RulesRegulations rulesRegulations) {
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("RulesRegulations.bin");
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
//                oos = new ObjectOutputStream(fos) ;
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(rulesRegulations);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if(oos != null) oos.close();
            } catch (IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    // security report
    public static ArrayList<SecurityReport> readSecurityReport() {
        ArrayList<SecurityReport> securityReportArrayList = new ArrayList<>() ;
        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            f = new File("SecurityReport.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            SecurityReport securityReport;
            try{
                while(true){
                    securityReport = (SecurityReport) ois.readObject();
                    securityReportArrayList.add(securityReport) ;
                }
            }
            catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("External Error: " + ex.getMessage());
        }
        finally {
            try {

                if(ois != null) ois.close();
            } catch (IOException ex) { }
        }
        return securityReportArrayList ;
    }

    public static void writeSecurityReport(SecurityReport securityReport) {
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("SecurityReport.bin");
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
//                oos = new ObjectOutputStream(fos) ;
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(securityReport);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if(oos != null) oos.close();
            } catch (IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    public static void updateSecurityReport(SecurityReport updatedReport) {
        File file = new File("SecurityReport.bin");
        ArrayList<SecurityReport> reportList = new ArrayList<>();

        // 1. Read all existing reports into memory
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                while (true) {
                    try {
                        SecurityReport report = (SecurityReport) ois.readObject();

                        // If this is the report we want to update, add the new version instead
                        // Note: This assumes SecurityReport has an 'id' or unique field to compare
                        if (report.getReportID() == updatedReport.getReportID()) {
                            reportList.add(updatedReport);
                        } else {
                            reportList.add(report);
                        }
                    } catch (EOFException e) {
                        break; // End of file reached
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error reading file: " + e.getMessage());
                return;
            }
        }

        // 2. Rewrite the file with the updated list
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            for (SecurityReport sr : reportList) {
                oos.writeObject(sr);
            }
            System.out.println("Report ID " + updatedReport.getReportID() + " updated successfully.");
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    public static void deleteSecurityReport(String reportID) {
        File file = new File("SecurityReport.bin");
        ArrayList<SecurityReport> reportList = new ArrayList<>();
        boolean found = false;

        if (!file.exists()) {
            System.out.println("File does not exist.");
            return;
        }

        // 1. Read all reports EXCEPT the one to be deleted
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                try {
                    SecurityReport report = (SecurityReport) ois.readObject();

                    if (Objects.equals(report.getReportID(), reportID)) {
                        found = true; // Mark that we found it, but don't add it to the list
                    } else {
                        reportList.add(report);
                    }
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        // 2. Rewrite the file with the remaining reports
        if (found) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                for (SecurityReport sr : reportList) {
                    oos.writeObject(sr);
                }
                System.out.println("Report ID " + reportID + " deleted successfully.");
            } catch (IOException e) {
                System.err.println("Error writing file: " + e.getMessage());
            }
        } else {
            System.out.println("Report ID " + reportID + " not found.");
        }
    }
}
