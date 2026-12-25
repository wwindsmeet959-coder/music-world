.class public final LJ1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ1/g;


# instance fields
.field public final synthetic a:I

.field public final b:LP1/m;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LP1/m;I)V
    .locals 0

    iput p3, p0, LJ1/c;->a:I

    iput-object p1, p0, LJ1/c;->c:Ljava/lang/Object;

    iput-object p2, p0, LJ1/c;->b:LP1/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lu2/d;)Ljava/lang/Object;
    .locals 8

    sget-object p1, LH1/f;->e:LH1/f;

    iget-object v0, p0, LJ1/c;->b:LP1/m;

    const/4 v1, 0x0

    iget-object v2, p0, LJ1/c;->c:Ljava/lang/Object;

    iget v3, p0, LJ1/c;->a:I

    packed-switch v3, :pswitch_data_0

    check-cast v2, Landroid/graphics/drawable/Drawable;

    sget-object v3, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    instance-of v3, v2, Landroid/graphics/drawable/VectorDrawable;

    if-nez v3, :cond_0

    instance-of v3, v2, LD1/a;

    if-eqz v3, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    new-instance v3, LJ1/d;

    if-eqz v1, :cond_2

    iget-object v4, v0, LP1/m;->b:Landroid/graphics/Bitmap$Config;

    iget-object v5, v0, LP1/m;->d:LQ1/g;

    iget-object v6, v0, LP1/m;->e:LQ1/f;

    iget-boolean v7, v0, LP1/m;->f:Z

    invoke-static {v2, v4, v5, v6, v7}, Lp3/d;->t(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;LQ1/g;LQ1/f;Z)Landroid/graphics/Bitmap;

    move-result-object v2

    iget-object v0, v0, LP1/m;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    new-instance v4, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v4, v0, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    move-object v2, v4

    :cond_2
    invoke-direct {v3, v2, v1, p1}, LJ1/d;-><init>(Landroid/graphics/drawable/Drawable;ZLH1/f;)V

    return-object v3

    :pswitch_0
    check-cast v2, Ljava/nio/ByteBuffer;

    :try_start_0
    new-instance v3, Lu3/h;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v3, v2}, Lu3/h;->write(Ljava/nio/ByteBuffer;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    new-instance v1, LJ1/m;

    iget-object v0, v0, LP1/m;->a:Landroid/content/Context;

    new-instance v0, LH1/p;

    const/4 v2, 0x0

    invoke-direct {v0, v3, v2}, LH1/p;-><init>(Lu3/j;Lp3/l;)V

    invoke-direct {v1, v0, v2, p1}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v1

    :catchall_0
    move-exception p1

    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    throw p1

    :pswitch_1
    new-instance v3, LJ1/d;

    iget-object v0, v0, LP1/m;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    new-instance v4, Landroid/graphics/drawable/BitmapDrawable;

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-direct {v4, v0, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    invoke-direct {v3, v4, v1, p1}, LJ1/d;-><init>(Landroid/graphics/drawable/Drawable;ZLH1/f;)V

    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
