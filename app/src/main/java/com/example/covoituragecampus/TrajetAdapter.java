package com.example.covoituragecampus;
// com/example/covoiturationcampus/ui/TrajetAdapter.java


// ... imports ...

public class TrajetAdapter extends RecyclerView.Adapter<TrajetAdapter.TrajetViewHolder> {

    private List<Trajet> trajetList;
    private final OnItemClickListener listener;

    // Interface pour le clic
    public interface OnItemClickListener {
        void onItemClick(Trajet trajet);
    }

    // Le constructeur reçoit la liste et le listener
    public TrajetAdapter(OnItemClickListener listener) {
        this.trajetList = new ArrayList<>();
        this.listener = listener;
    }

    // Méthode pour mettre à jour la liste (appelée par l'observer)
    public void updateList(List<Trajet> newList) {
        this.trajetList = newList;
        notifyDataSetChanged(); // Simple mais efficace pour commencer
    }

    @NonNull
    @Override
    public TrajetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_trjet, parent, false);
        return new TrajetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrajetViewHolder holder, int position) {
        Trajet trajet = trajetList.get(position);
        holder.bind(trajet, listener);
    }

    @Override
    public int getItemCount() {
        return trajetList.size();
    }

    // Le ViewHolder lie les données aux vues
    public static class TrajetViewHolder extends RecyclerView.ViewHolder {
        // ... vos vues (TextView, ImageView, etc.) ...

        public TrajetViewHolder(@NonNull View itemView) {
            super(itemView);
            // ... findViewById ...
        }

        public void bind(final Trajet trajet, final OnItemClickListener listener) {
            // ... mettez à jour les vues avec les données du trajet ...
            // textViewDestination.setText(trajet.getDestination());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(trajet);
                }
            });
        }
    }
}