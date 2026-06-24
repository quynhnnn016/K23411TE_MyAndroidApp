package com.quynhnnn.adapters;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.Department;
import com.quynhnnn.models.Employee;

import java.util.ArrayList;

public class EmployeeExpandableAdapter extends BaseExpandableListAdapter {
    private Activity context;
    private ArrayList<Department> listOfDepartment;

    public EmployeeExpandableAdapter(Activity context, ArrayList<Department> listOfDepartment) {
        this.context = context;
        this.listOfDepartment = listOfDepartment;
    }

    @Override
    public int getGroupCount() {
        return listOfDepartment.size();
    }

    @Override
    public int getChildrenCount(int groupPosition) {
        return listOfDepartment.get(groupPosition).getListOfEmployee().size();
    }

    @Override
    public Object getGroup(int groupPosition) {
        return listOfDepartment.get(groupPosition);
    }

    @Override
    public Object getChild(int groupPosition, int childPosition) {
        return listOfDepartment.get(groupPosition).getListOfEmployee().get(childPosition);
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            convertView = inflater.inflate(R.layout.item_department_group, null);
        }
        TextView txtGroupName = convertView.findViewById(R.id.txtGroupName);
        Department dept = (Department) getGroup(groupPosition);
        txtGroupName.setText(dept.getDepartmentName());
        return convertView;
    }

    @Override
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            convertView = inflater.inflate(R.layout.item_custom_employee, null);
        }
        Employee emp = (Employee) getChild(groupPosition, childPosition);
        
        TextView txtId = convertView.findViewById(R.id.txtId);
        TextView txtName = convertView.findViewById(R.id.txtName);
        TextView txtPhone = convertView.findViewById(R.id.txtPhone);
        txtId.setText(emp.getId());
        txtName.setText(emp.getName());
        txtPhone.setText(emp.getPhone());

        ImageView imgCall = convertView.findViewById(R.id.imgCall);
        ImageView imgSms = convertView.findViewById(R.id.imgSms);

        imgCall.setOnClickListener(v -> {
            Intent intentCall = new Intent(Intent.ACTION_DIAL);
            intentCall.setData(Uri.parse("tel:" + emp.getPhone()));
            context.startActivity(intentCall);
        });

        imgSms.setOnClickListener(v -> {
            Intent intentSms = new Intent(Intent.ACTION_SENDTO);
            intentSms.setData(Uri.parse("smsto:" + emp.getPhone()));
            context.startActivity(intentSms);
        });

        return convertView;
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }
}
