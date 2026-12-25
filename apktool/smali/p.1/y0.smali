.class public final Lp/y0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lp/z0;


# direct methods
.method public synthetic constructor <init>(Lp/z0;I)V
    .locals 0

    iput p2, p0, Lp/y0;->e:I

    iput-object p1, p0, Lp/y0;->f:Lp/z0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lp/y0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp/y0;->f:Lp/z0;

    iget-object v0, v0, Lp/z0;->q:Lp/C0;

    iget-object v0, v0, Lp/C0;->d:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v0

    int-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lp/y0;->f:Lp/z0;

    iget-object v0, v0, Lp/z0;->q:Lp/C0;

    iget-object v0, v0, Lp/C0;->a:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v0

    int-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
