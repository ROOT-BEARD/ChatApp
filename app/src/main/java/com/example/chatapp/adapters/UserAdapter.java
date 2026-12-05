package com.example.chatapp.adapters;

import android.graphics.Bitmap;

import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chatapp.listeners.UserListener;
import com.example.chatapp.modules.User;

import com.example.chatapp.databinding.ItemContainerUserBinding;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private final List<User> users;
    private final UserListener userListener;

    /**
     * constructor
     *
     * @param users
     * @param userListener
     */
    public UserAdapter(List<User> users, UserListener userListener){
        this.users = users;
        this.userListener = userListener;
    }

    /***
     *
     * @param parent The ViewGroup into which the new View will be added after it is bound to
     *               an adapter position.
     * @param viewType The view type of the new View.
     *
     * @return a user view holder
     */
    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemContainerUserBinding itemContainerUserBinding = ItemContainerUserBinding
                .inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new UserViewHolder(itemContainerUserBinding);
    }

    /***
     * @param holder The ViewHolder which should be updated to represent the contents of the
     *        item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        holder.setUserData(users.get(position));
    }

    /***
     * @return the size of the users
     */
    @Override
    public int getItemCount() {
        return users.size();
    }

    class UserViewHolder extends RecyclerView.ViewHolder{
        ItemContainerUserBinding binding;

        /***
         * sets up the binding
         *
         * @param itemContainerUserBinding
         */
        public UserViewHolder(ItemContainerUserBinding itemContainerUserBinding){
            super(itemContainerUserBinding.getRoot());
            binding = itemContainerUserBinding;
        }

        /***
         * binds the user data, such as name, email, and profile image, to the container
         * along with seeing the onclick listener
         *
         * @param user the current user
         */
        void setUserData(User user){
            binding.textName.setText(user.name);
            binding.textEmail.setText(user.email);
            binding.imageProfile.setImageBitmap(getUserImage(user.image));

            binding.getRoot().setOnClickListener(v-> userListener.onUserClick(user));
        }
    }

    /**
     * converts a string image back into a bitmap
     *
     * @param encodedImage the users profile image in the form of a string
     */
    private Bitmap getUserImage(String encodedImage){
        byte [] bytes = Base64.decode(encodedImage, Base64.DEFAULT);

        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
    }


}
