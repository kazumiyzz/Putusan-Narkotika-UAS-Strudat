package com.umm.strudat.io;

import com.umm.strudat.model.Putusan;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.structures.CustomHashMap;
import java.io.*;

public class CsvPutusanLoader {
    public static class LoadReport {
        public final CustomArrayList<Putusan> records;
        public final int duplicateSkipped;
        public final int invalidSkipped;

        public LoadReport(CustomArrayList<Putusan> records, int duplicateSkipped, int invalidSkipped) {
            this.records = records;
            this.duplicateSkipped = duplicateSkipped;
            this.invalidSkipped = invalidSkipped;
        }
    }

    public static LoadReport loadFromCsv(String filePath) throws IOException {
        CustomArrayList<Putusan> records = new CustomArrayList<>();
        CustomHashMap<String, Boolean> seenIds = new CustomHashMap<>();
        int duplicates = 0, invalids = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            if (br.readLine() == null) return new LoadReport(records, 0, 0);
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] cols = parseCsvLine(line);
                if (cols.length < 10) { invalids++; continue; }
                try {
                    String caseId = cols[0].trim();
                    if (caseId.isEmpty()) { invalids++; continue; }
                    if (seenIds.containsKey(caseId)) { duplicates++; continue; }
                    Putusan p = new Putusan(
                            caseId, cols[1].trim(), cols[2].trim(), cols[3].trim(), cols[4].trim(),
                            parseNullableDouble(cols[5]), cols[6].trim(),
                            Integer.parseInt(cols[7].trim()), parseNullableDouble(cols[8]),
                            Integer.parseInt(cols[9].trim()), cols.length > 10 ? cols[10].trim() : ""
                    );
                    seenIds.put(caseId, Boolean.TRUE);
                    records.add(p);
                } catch (Exception ex) { invalids++; }
            }
        }
        return new LoadReport(records, duplicates, invalids);
    }

    private static Double parseNullableDouble(String raw) {
        return (raw == null || raw.trim().isEmpty()) ? null : Double.parseDouble(raw.trim());
    }

    private static String[] parseCsvLine(String line) {
        CustomArrayList<String> tokens = new CustomArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') inQuotes = !inQuotes;
            else if (c == ',' && !inQuotes) { tokens.add(sb.toString()); sb.setLength(0); }
            else sb.append(c);
        }
        tokens.add(sb.toString());
        String[] result = new String[tokens.size()];
        for (int i = 0; i < tokens.size(); i++) result[i] = tokens.get(i);
        return result;
    }
}
