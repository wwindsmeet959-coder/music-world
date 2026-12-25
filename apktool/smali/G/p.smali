.class public final LG/p;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lq2/e;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V
    .locals 0

    iput p6, p0, LG/p;->e:I

    iput-object p1, p0, LG/p;->g:Ljava/lang/Object;

    iput-object p2, p0, LG/p;->h:Ljava/lang/Object;

    iput-object p3, p0, LG/p;->i:Ljava/lang/Object;

    iput-object p4, p0, LG/p;->j:Lq2/e;

    iput p5, p0, LG/p;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LG/p;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/p;->f:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, LG/p;->g:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LL2/c;

    iget-object p1, p0, LG/p;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV/q;

    iget-object p1, p0, LG/p;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lv/E;

    iget-object p1, p0, LG/p;->j:Lq2/e;

    move-object v4, p1

    check-cast v4, LD2/e;

    invoke-static/range {v1 .. v6}, Ld1/d;->b(LL2/c;LV/q;Lv/E;LD2/e;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/p;->f:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LG/p;->j:Lq2/e;

    move-object v3, p1

    check-cast v3, LA/w;

    iget-object p1, p0, LG/p;->g:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lq/g;

    iget-object p1, p0, LG/p;->h:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LD2/a;

    iget-object p1, p0, LG/p;->i:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV/q;

    invoke-static/range {v0 .. v5}, Lq/o;->c(Lq/g;LD2/a;LV/q;LA/w;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/p;->f:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LG/p;->j:Lq2/e;

    move-object v3, p1

    check-cast v3, LR/a;

    iget-object p1, p0, LG/p;->g:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, LG/f;

    iget-object p1, p0, LG/p;->h:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LG/E;

    iget-object p1, p0, LG/p;->i:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LG/N;

    invoke-static/range {v0 .. v5}, LG/q;->a(LG/f;LG/E;LG/N;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
