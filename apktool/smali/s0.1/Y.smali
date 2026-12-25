.class public final Ls0/Y;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ls0/Z;


# direct methods
.method public synthetic constructor <init>(Ls0/Z;I)V
    .locals 0

    iput p2, p0, Ls0/Y;->e:I

    iput-object p1, p0, Ls0/Y;->f:Ls0/Z;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ls0/Y;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lu0/D;

    check-cast p2, Ls0/Z;

    iget-object p2, p1, Lu0/D;->A:Ls0/D;

    iget-object v0, p0, Ls0/Y;->f:Ls0/Z;

    if-nez p2, :cond_0

    new-instance p2, Ls0/D;

    iget-object v1, v0, Ls0/Z;->a:Ls0/c0;

    invoke-direct {p2, p1, v1}, Ls0/D;-><init>(Lu0/D;Ls0/c0;)V

    iput-object p2, p1, Lu0/D;->A:Ls0/D;

    :cond_0
    iput-object p2, v0, Ls0/Z;->b:Ls0/D;

    invoke-virtual {v0}, Ls0/Z;->a()Ls0/D;

    move-result-object p1

    invoke-virtual {p1}, Ls0/D;->e()V

    invoke-virtual {v0}, Ls0/Z;->a()Ls0/D;

    move-result-object p1

    iget-object p2, p1, Ls0/D;->f:Ls0/c0;

    iget-object v0, v0, Ls0/Z;->a:Ls0/c0;

    if-eq p2, v0, :cond_1

    iput-object v0, p1, Ls0/D;->f:Ls0/c0;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Ls0/D;->f(Z)V

    const/4 v0, 0x7

    iget-object p1, p1, Ls0/D;->d:Lu0/D;

    invoke-static {p1, p2, v0}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lu0/D;

    check-cast p2, LD2/e;

    iget-object v0, p0, Ls0/Y;->f:Ls0/Z;

    invoke-virtual {v0}, Ls0/Z;->a()Ls0/D;

    move-result-object v0

    new-instance v1, Ls0/z;

    iget-object v2, v0, Ls0/D;->s:Ljava/lang/String;

    invoke-direct {v1, v0, p2, v2}, Ls0/z;-><init>(Ls0/D;LD2/e;Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Lu0/D;->W(Ls0/H;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lu0/D;

    check-cast p2, LJ/r;

    iget-object p1, p0, Ls0/Y;->f:Ls0/Z;

    invoke-virtual {p1}, Ls0/Z;->a()Ls0/D;

    move-result-object p1

    iput-object p2, p1, Ls0/D;->e:LJ/r;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
