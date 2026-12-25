.class public final Lp/z;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lp/A;


# direct methods
.method public synthetic constructor <init>(Lp/A;I)V
    .locals 0

    iput p2, p0, Lp/z;->e:I

    iput-object p1, p0, Lp/z;->f:Lp/A;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lp/z;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, Lp/z;->f:Lp/A;

    iget-boolean v0, p1, Lp/j;->w:Z

    if-eqz v0, :cond_0

    iget-object p1, p1, Lp/j;->x:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, Lp/z;->f:Lp/A;

    iget-object p1, p1, Lp/A;->L:LD2/a;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, Lp/z;->f:Lp/A;

    iget-object p1, p1, Lp/A;->M:LD2/a;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
