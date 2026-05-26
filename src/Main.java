import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scan = new Scanner(System.in);
        sozdanie a = new sozdanie();
        tablica a1 = new tablica();
        zapolnenie a3 = new zapolnenie();
        otkritie a4 = new otkritie();
        excel a5 = new excel();
        a.sozd();
        list tabl = new list();
        vivod tabl1=new vivod();
        udalenie tabl3= new udalenie();
        while(true) {
            System.out.println("Выберите действие");
            System.out.println("1.Заполнить массивы");
            System.out.println("2.Вывести массивы");
            System.out.println("3.Вывести массивы в таблицу");
            System.out.println("4.Вывести таблицу в массивы");
            System.out.println("5.Удалить элемент по id");
            System.out.println("6.Вывод всех таблиц");
            System.out.println("7.Вывод данных в exel");
            System.out.println("0.Завершение работы");
            int vib = scan.nextInt();
            if (vib == 1) {
                tabl.random();
                tabl.input();
            }
            if (vib == 2) {
                tabl1.viv(tabl);
            }
            if(vib==3){
                a3.zap(a,tabl);
            }
            if(vib ==0){
                break;
            }
            if(vib==4){
                a4.otkr(a,tabl);
            }
            if(vib==5){
                tabl3.udal(tabl);
            }
            if(vib==6){
                a1.tabli(a);
            }
            if(vib==7){
                a5.exel(a,tabl);
            }
        }
    }
}
class sozdanie extends list{
    Scanner scan = new Scanner(System.in);
    String tablename;
    Statement stat;
    Connection conn;
    void sozd()throws SQLException{
        Scanner scan = new Scanner(System.in);
        String postgresssqlurl = "jdbc:postgresql://localhost:5432/postgres";
        System.out.println("Введите название таблицы");
        tablename = scan.nextLine();
        try {
            conn = DriverManager.getConnection(postgresssqlurl, "postgres", "ae123");
            System.out.println("Подключение прошло успешно");
        } catch (SQLException e) {
            System.out.println("Не удалось подключится к базе данных");
            System.out.println(e);
        }
        if (conn == null) {
            System.out.println("Нет подключения к БД");
        }
        stat = conn.createStatement();
    }
}
class vivod extends list{
    void viv(list x1){
        for(int i=0;i<10;i++){
            System.out.println((i+1)+"."+x1.t2[i]);
        }
        for(int i=0;i<1000;i++){
            System.out.println((i+1)+"."+x1.t1[i]);
        }
    }
}
class tablica extends list{
    void tabli(sozdanie x1) throws SQLException {
        if (x1.stat == null) {
            throw new SQLException("Statement не инициализирован");
        }

        String query = "SELECT table_name " +
                "FROM information_schema.tables " +
                "WHERE table_schema = 'public' " +
                "AND table_type = 'BASE TABLE' " +
                "ORDER BY table_name";

        ResultSet rs = x1.stat.executeQuery(query);

        System.out.println("\n=== Список всех таблиц в базе данных ===");
        int count = 0;
        while (rs.next()) {
            count++;
            String tableName = rs.getString("table_name");
            System.out.println(count + ". " + tableName);
        }

        if (count == 0) {
            System.out.println("Таблиц в базе данных не найдено");
        } else {
            System.out.println("Всего таблиц: " + count);
        }

        rs.close();
    }
}
class zapolnenie extends list{
    void zap(sozdanie x1,list x2)throws SQLException{
        String createTableSQL = "CREATE TABLE IF NOT EXISTS " + x1.tablename + " (" +
                "tt1 INT, " +
                "tt2 VARCHAR(50))";
        x1.stat.executeUpdate(createTableSQL);
        System.out.println("Таблица '" + x1.tablename + "' создана");
        String clearTableSQL = "DELETE FROM " + x1.tablename;
        x1.stat.executeUpdate(clearTableSQL);
        String insertSQL = "INSERT INTO " + x1.tablename + " (tt1, tt2) VALUES (?, ?)";
        PreparedStatement pstmt = x1.conn.prepareStatement(insertSQL);

        for (int i = 0; i < 1000; i++) {
            int tt1 = x2.t1[i];
            pstmt.setInt(1, tt1);
            pstmt.setNull(2, Types.VARCHAR);
            pstmt.executeUpdate();
        }
        for (int i = 0; i < 10; i++) {
            String tt2 = x2.t2[i];
            pstmt.setNull(1, Types.INTEGER);
            pstmt.setString(2, tt2);
            pstmt.executeUpdate();
        }
        pstmt.close();
    }
}
class otkritie extends  list{
    void otkr(sozdanie x1,list x2)throws SQLException{
        if (x1.stat == null) {
            throw new SQLException("Statement не инициализирован");
        }
        String selectSQL1 = "SELECT tt1 FROM " + x1.tablename +
                " WHERE tt1 IS NOT NULL LIMIT 1000";
        try (Statement stat = x1.conn.createStatement();
             ResultSet rs = stat.executeQuery(selectSQL1)) {
            int rowIndex = 0;
            while (rs.next() && rowIndex < 1000) {
                x2.t1[rowIndex] = rs.getInt("tt1");
                rowIndex++;
            }
        }
        String selectSQL2 = "SELECT tt2 FROM " + x1.tablename +
                " WHERE tt2 IS NOT NULL LIMIT 10";
        try (Statement stat = x1.conn.createStatement();
             ResultSet rs = stat.executeQuery(selectSQL2)) {
            int rowIndex = 0;
            while (rs.next() && rowIndex < 10) {
                x2.t2[rowIndex] = rs.getString("tt2");
                rowIndex++;
            }
        }
    }
}
class udalenie extends list{
    void udal(list x1){
        System.out.println("Введите номер таблицы(1 или 2)");
        int TAB = scan.nextInt();
        if (TAB==1){
            System.out.println("Введите id элемента");
            int tab2 = scan.nextInt();
            for(int i=0;i<1000;i++){
                if (i+1==tab2){x1.t1[i]=0;}
            }
        }
        if (TAB==2){
            System.out.println("Введите id элемента");
            int tab2 = scan.nextInt();
            for(int i=0;i<10;i++){
                if (i+1==tab2){x1.t2[i]=null;}
            }
        }
    }
}
class excel extends list{
    void exel(sozdanie x1,list x2) {
        String filePath = System.getProperty("user.home") + "/Desktop/data_" + x1.tablename + ".csv";

        try (java.io.PrintWriter writer = new java.io.PrintWriter(
                new java.io.OutputStreamWriter(new java.io.FileOutputStream(filePath), "UTF-8"))) {
            writer.print('\ufeff');

            for (int i = 0; i < 1000; i++) {
                writer.println((i + 1) + ";" + x2.t1[i] + ";");
            }
            writer.println("\n\n");

            for (int i = 0; i < 10; i++) {
                String value = (x2.t2[i] != null) ? x2.t2[i] : "";
                writer.println((i + 1) + ";\"" + value);
            }

            System.out.println("\n Данные экспортированы в один CSV файл!");
            System.out.println(" Файл: " + filePath);
            System.out.println(" При открытии в Excel выберите:");
            System.out.println("   - Кодировка: UTF-8");
            System.out.println("   - Разделитель: точка с запятой (;)");

        } catch (java.io.IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }
}