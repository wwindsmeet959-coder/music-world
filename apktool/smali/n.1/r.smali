.class public final Ln/r;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IJJ)V
    .locals 0

    iput p3, p0, Ln/r;->e:I

    iput-object p1, p0, Ln/r;->h:Ljava/lang/Object;

    iput-wide p4, p0, Ln/r;->f:J

    iput-wide p6, p0, Ln/r;->g:J

    iput-object p2, p0, Ln/r;->i:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Ln/r;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v1, p1

    check-cast v1, Lu0/F;

    invoke-virtual {v1}, Lu0/F;->c()V

    iget-object p1, p0, Ln/r;->i:Ljava/lang/Object;

    move-object v8, p1

    check-cast v8, Le0/c;

    const/16 v9, 0x68

    iget-object p1, p0, Ln/r;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Lc0/p;

    iget-wide v3, p0, Ln/r;->f:J

    iget-wide v5, p0, Ln/r;->g:J

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/P;

    iget-wide v0, p0, Ln/r;->f:J

    const/16 v2, 0x20

    shr-long v3, v0, v2

    long-to-int v3, v3

    iget-wide v4, p0, Ln/r;->g:J

    shr-long v6, v4, v2

    long-to-int v2, v6

    add-int/2addr v3, v2

    const-wide v6, 0xffffffffL

    and-long/2addr v0, v6

    long-to-int v0, v0

    and-long v1, v4, v6

    long-to-int v1, v1

    add-int/2addr v0, v1

    iget-object v1, p0, Ln/r;->i:Ljava/lang/Object;

    check-cast v1, LS/h;

    iget-object v2, p0, Ln/r;->h:Ljava/lang/Object;

    check-cast v2, Ls0/Q;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v0}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v3

    invoke-static {p1, v2}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v5, v2, Ls0/Q;->h:J

    invoke-static {v3, v4, v5, v6}, LP0/h;->c(JJ)J

    move-result-wide v3

    const/4 p1, 0x0

    invoke-virtual {v2, v3, v4, p1, v1}, Ls0/Q;->q0(JFLD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
