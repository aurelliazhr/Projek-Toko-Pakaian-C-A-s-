## How to Clone (Jika Belum Memiliki Filenya)

**PASTIKAN GIT, NODEJS, DAN COMPOSER SUDAH DIINSTALL**

1. Dilakukan saat membuat repository Git baru di direktori proyek.
   ``` bash
    $ git clone https://github.com/aurelliazhr/Projek-Toko-Pakaian-C-A-s-.git
    ``` 
2. ``` bash
   $ cd Projek-Toko-Pakaian-C-A-s-
   ```
3. ``` bash
   $ composer update
   ```
4. ``` bash
   $ npm update
   ```
5. ``` bash
   $ cp .env.example .env
   ```
6. ``` bash
   $ php artisan key:generate
   ```
7. ``` bash
   $ php artisan migrate
   ```

## How to Pull

1. ``` bash
   git pull origin master
   ```

## How to Push

1.  ``` bash
    git add .
    ```
2. ``` bash
   git commit -m "Isi Pesan"
   ```
3. ``` bash
   git push origin master
   ```
