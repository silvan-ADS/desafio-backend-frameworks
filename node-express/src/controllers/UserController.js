const UserModel = require('../models/UserModel');

exports.getUsers = (req, res) => {
    res.json({ message: "Lista de usuarios enviada pelo Controller do Node" });
}; 