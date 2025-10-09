import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JTable0 {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Table Practice");
        

        Object data[][] = {
           {1 , "Wony", 'C'},
           {2, "Jany" , 'D'},
           {3, "Jeonghan", 'A'}
        };

        String column[] = {"ID", "Name", "Score"};
        DefaultTableModel model = new DefaultTableModel(data, column){};

        JTable table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);

        frame.add(scroll);
        frame.setSize(500,600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
