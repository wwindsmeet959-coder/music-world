.class public final LL0/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    iput p4, p0, LL0/e;->e:I

    iput-object p1, p0, LL0/e;->g:Ljava/lang/Object;

    iput-wide p2, p0, LL0/e;->f:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LL0/e;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LL0/e;->g:Ljava/lang/Object;

    check-cast v0, Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v1, p0, LL0/e;->f:J

    invoke-interface {v0, v1, v2}, Ls0/G;->c(J)Ls0/Q;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LL0/e;->g:Ljava/lang/Object;

    check-cast v0, Lc0/p;

    check-cast v0, Lc0/N;

    iget-wide v1, p0, LL0/e;->f:J

    invoke-virtual {v0, v1, v2}, Lc0/N;->M(J)Landroid/graphics/Shader;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
