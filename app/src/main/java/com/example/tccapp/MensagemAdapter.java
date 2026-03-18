//package com.example.tccapp;
//
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.example.tccapp.R;
//import com.example.tccapp.entity.Mensagem;
//
//import java.util.List;
//
//public class MensagemAdapter extends RecyclerView.Adapter<MensagemAdapter.ViewHolder> {
//
//    List<Mensagem> lista;
//
//    public MensagemAdapter(List<Mensagem> lista) {
//        this.lista = lista;
//    }
//
//    public static class ViewHolder extends RecyclerView.ViewHolder {
//
//        TextView txtUsuario, txtMensagem;
//
//        public ViewHolder(View itemView) {
//            super(itemView);
//
//            txtUsuario = itemView.findViewById(R.id.txtUsuario);
//            txtMensagem = itemView.findViewById(R.id.txtMensagem);
//        }
//    }
//
//    @Override
//    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
//
//        View view = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.item_mensagem, parent, false);
//
//        return new ViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(ViewHolder holder, int position) {
//
//        Mensagem msg = lista.get(position);
//
//        holder.txtUsuario.setText(msg.getUsuario());
//        holder.txtMensagem.setText(msg.getMensagem());
//    }
//
//    @Override
//    public int getItemCount() {
//        return lista.size();
//    }
//}