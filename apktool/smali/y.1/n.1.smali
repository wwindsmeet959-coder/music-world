.class public final Ly/n;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/G0;

.field public final synthetic g:LD2/c;


# direct methods
.method public synthetic constructor <init>(Ly/G0;LD2/c;I)V
    .locals 0

    iput p3, p0, Ly/n;->e:I

    iput-object p1, p0, Ly/n;->f:Ly/G0;

    iput-object p2, p0, Ly/n;->g:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ly/n;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/J;

    iget-object p1, p0, Ly/n;->f:Ly/G0;

    iget-object v0, p1, Ly/G0;->d:LT/t;

    iget-object v1, p0, Ly/n;->g:LD2/c;

    invoke-virtual {v0, v1}, LT/t;->add(Ljava/lang/Object;)Z

    new-instance v0, Lo/J;

    const/16 v2, 0x9

    invoke-direct {v0, p1, v1, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    :pswitch_0
    check-cast p1, LD0/G;

    iget-object v0, p0, Ly/n;->f:Ly/G0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Ly/G0;->b:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, Ly/n;->g:LD2/c;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
