.class public final LC/b0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lq/n;

.field public final synthetic g:LC/X;


# direct methods
.method public synthetic constructor <init>(Lq/n;LC/X;I)V
    .locals 0

    iput p3, p0, LC/b0;->e:I

    iput-object p1, p0, LC/b0;->f:Lq/n;

    iput-object p2, p0, LC/b0;->g:LC/X;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LC/b0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC/b0;->g:LC/X;

    invoke-virtual {v0}, LC/X;->m()V

    sget-object v0, Lq/k;->a:Lq/k;

    iget-object v1, p0, LC/b0;->f:Lq/n;

    iget-object v1, v1, Lq/n;->a:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC/b0;->g:LC/X;

    invoke-virtual {v0}, LC/X;->l()V

    sget-object v0, Lq/k;->a:Lq/k;

    iget-object v1, p0, LC/b0;->f:Lq/n;

    iget-object v1, v1, Lq/n;->a:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LC/b0;->g:LC/X;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LC/X;->b(Z)V

    sget-object v0, Lq/k;->a:Lq/k;

    iget-object v1, p0, LC/b0;->f:Lq/n;

    iget-object v1, v1, Lq/n;->a:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LC/b0;->g:LC/X;

    invoke-virtual {v0}, LC/X;->d()V

    sget-object v0, Lq/k;->a:Lq/k;

    iget-object v1, p0, LC/b0;->f:Lq/n;

    iget-object v1, v1, Lq/n;->a:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
