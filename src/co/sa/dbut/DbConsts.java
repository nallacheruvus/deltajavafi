package co.sa.dbut;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import co.sa.mods.RegAddView;

public interface DbConsts {
	String connStr="jdbc:mysql://localhost:3306/deltajavanov";
	String uname="root";
	String pass="admin";
	String queryFirst="select * from regaddview";
	BlockingQueue<RegAddView> myQueue=new ArrayBlockingQueue<RegAddView>(10);
}
