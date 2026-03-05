/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Asus
 */
public class DanhMucMenuBean {
    private String kind;
    private JPanel jpnItem;
    private JLabel jlbItem;

    public DanhMucMenuBean() {
    }

    public DanhMucMenuBean(String kind, JPanel jpnItem, JLabel jlbItem) {
        this.kind = kind;
        this.jpnItem = jpnItem;
        this.jlbItem = jlbItem;
    }

    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public JPanel getJpnItem() {
        return jpnItem;
    }

    public void setJpnItem(JPanel jpnItem) {
        this.jpnItem = jpnItem;
    }

    public JLabel getJlbItem() {
        return jlbItem;
    }

    public void setJlbItem(JLabel jlbItem) {
        this.jlbItem = jlbItem;
    }
    
    
}
