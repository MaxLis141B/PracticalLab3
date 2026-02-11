public class task1 {
    interface Connection { void open(); }
    interface Command { void execute(String query); }

    class PostgresConnection implements Connection { public void open() { System.out.println("PG Connected"); } }
    class PostgresCommand implements Command { public void execute(String q) { System.out.println("PG Executing: " + q); } }

    class MongoConnection implements Connection { public void open() { System.out.println("Mongo Connected"); } }
    class MongoCommand implements Command { public void execute(String q) { System.out.println("Mongo Querying: " + q); } }

    interface DbFactory {
        Connection createConnection();
        Command createCommand();
    }

    class PostgresFactory implements DbFactory {
        public Connection createConnection() { return new PostgresConnection(); }
        public Command createCommand() { return new PostgresCommand(); }
    }

}
