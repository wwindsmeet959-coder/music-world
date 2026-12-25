.class public final LC/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lq2/e;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LR/a;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LC/a;->e:I

    .line 1
    iput-object p1, p0, LC/a;->f:Lq2/e;

    iput-object p2, p0, LC/a;->h:Ljava/lang/Object;

    iput-object p3, p0, LC/a;->i:Ljava/lang/Object;

    iput p4, p0, LC/a;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V
    .locals 0

    .line 2
    iput p5, p0, LC/a;->e:I

    iput-object p1, p0, LC/a;->h:Ljava/lang/Object;

    iput-object p2, p0, LC/a;->i:Ljava/lang/Object;

    iput-object p3, p0, LC/a;->f:Lq2/e;

    iput p4, p0, LC/a;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/a;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, LC/a;->i:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Object;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    iget v0, p0, LC/a;->g:I

    or-int/lit8 v0, v0, 0x1

    invoke-static {v0}, LJ/d;->Z(I)I

    move-result v0

    iget-object v1, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v1, Ly/G0;

    iget-object v2, p0, LC/a;->f:Lq2/e;

    check-cast v2, LD2/c;

    invoke-virtual {v1, p2, v2, p1, v0}, Ly/G0;->b([Ljava/lang/Object;LD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->i:Ljava/lang/Object;

    check-cast v0, LC/X;

    iget-object v1, p0, LC/a;->f:Lq2/e;

    check-cast v1, LR/a;

    iget-object v2, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v2, LV/q;

    invoke-static {v2, v0, v1, p1, p2}, Ly/X;->e(LV/q;LC/X;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v0, Lu0/f0;

    iget-object v1, p0, LC/a;->i:Ljava/lang/Object;

    check-cast v1, Lv0/W;

    iget-object v2, p0, LC/a;->f:Lq2/e;

    check-cast v2, LR/a;

    invoke-static {v0, v1, v2, p1, p2}, Lv0/f0;->a(Lu0/f0;Lv0/W;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->i:Ljava/lang/Object;

    iget-object v1, p0, LC/a;->f:Lq2/e;

    check-cast v1, LR/a;

    iget-object v2, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v2, Lv/N;

    invoke-virtual {v2, v0, v1, p1, p2}, Lv/N;->e(Ljava/lang/Object;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->f:Lq2/e;

    check-cast v0, LD2/e;

    iget-object v1, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v1, Ls0/Z;

    iget-object v2, p0, LC/a;->i:Ljava/lang/Object;

    check-cast v2, LV/q;

    invoke-static {v1, v2, v0, p1, p2}, Ls0/W;->c(Ls0/Z;LV/q;LD2/e;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->f:Lq2/e;

    check-cast v0, LR/a;

    iget-object v1, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v1, Lq/b;

    iget-object v2, p0, LC/a;->i:Ljava/lang/Object;

    check-cast v2, LV/q;

    invoke-static {v1, v2, v0, p1, p2}, Lq/o;->a(Lq/b;LV/q;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->i:Ljava/lang/Object;

    iget-object v1, p0, LC/a;->f:Lq2/e;

    check-cast v1, LR/a;

    iget-object v2, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v2, LS/i;

    invoke-virtual {v2, v0, v1, p1, p2}, LS/i;->e(Ljava/lang/Object;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    or-int/lit8 p2, p2, 0x1

    iget-object v0, p0, LC/a;->h:Ljava/lang/Object;

    iget-object v1, p0, LC/a;->i:Ljava/lang/Object;

    iget-object v2, p0, LC/a;->f:Lq2/e;

    check-cast v2, LR/a;

    invoke-virtual {v2, v0, v1, p1, p2}, LR/a;->e(Ljava/lang/Object;Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/a;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/a;->i:Ljava/lang/Object;

    check-cast v0, LV/d;

    iget-object v1, p0, LC/a;->f:Lq2/e;

    check-cast v1, LR/a;

    iget-object v2, p0, LC/a;->h:Ljava/lang/Object;

    check-cast v2, LC/n;

    invoke-static {v2, v0, v1, p1, p2}, Lp3/d;->e(LC/n;LV/d;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
