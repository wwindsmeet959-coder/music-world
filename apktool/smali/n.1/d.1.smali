.class public final Ln/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:LV/q;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lq2/e;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;II)V
    .locals 0

    .line 1
    iput p7, p0, Ln/d;->e:I

    iput-object p1, p0, Ln/d;->f:Ljava/lang/Object;

    iput-object p2, p0, Ln/d;->g:LV/q;

    iput-object p3, p0, Ln/d;->h:Ljava/lang/Object;

    iput-object p4, p0, Ln/d;->i:Ljava/lang/Object;

    iput-object p5, p0, Ln/d;->j:Lq2/e;

    iput p6, p0, Ln/d;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lq/g;LD2/a;LV/q;Lq/b;LA/w;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Ln/d;->e:I

    .line 2
    iput-object p1, p0, Ln/d;->f:Ljava/lang/Object;

    iput-object p2, p0, Ln/d;->h:Ljava/lang/Object;

    iput-object p3, p0, Ln/d;->g:LV/q;

    iput-object p4, p0, Ln/d;->i:Ljava/lang/Object;

    iput-object p5, p0, Ln/d;->j:Lq2/e;

    iput p6, p0, Ln/d;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Ln/d;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/d;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, Ln/d;->j:Lq2/e;

    move-object v5, p1

    check-cast v5, LA/w;

    iget-object p1, p0, Ln/d;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LD2/a;

    iget-object v3, p0, Ln/d;->g:LV/q;

    iget-object p1, p0, Ln/d;->f:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lq/g;

    iget-object p1, p0, Ln/d;->i:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lq/b;

    invoke-static/range {v1 .. v7}, Lq/o;->d(Lq/g;LD2/a;LV/q;Lq/b;LA/w;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/d;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, Ln/d;->j:Lq2/e;

    move-object v4, p1

    check-cast v4, LR/a;

    iget-object p1, p0, Ln/d;->f:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lo/h0;

    iget-object v1, p0, Ln/d;->g:LV/q;

    iget-object p1, p0, Ln/d;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ln/v;

    iget-object p1, p0, Ln/d;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ln/w;

    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/a;->c(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/d;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, Ln/d;->j:Lq2/e;

    move-object v4, p1

    check-cast v4, LR/a;

    iget-object p1, p0, Ln/d;->f:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lo/h0;

    iget-object p1, p0, Ln/d;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ln/v;

    iget-object p1, p0, Ln/d;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ln/w;

    iget-object v1, p0, Ln/d;->g:LV/q;

    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/a;->a(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
