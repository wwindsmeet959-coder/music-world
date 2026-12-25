.class public final Ln/h;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LV/q;

.field public final synthetic g:Z

.field public final synthetic h:Lq2/e;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/io/Serializable;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLq/b;LV/q;LD2/f;LD2/a;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Ln/h;->e:I

    .line 1
    iput-object p1, p0, Ln/h;->l:Ljava/io/Serializable;

    iput-boolean p2, p0, Ln/h;->g:Z

    iput-object p3, p0, Ln/h;->j:Ljava/lang/Object;

    iput-object p4, p0, Ln/h;->f:LV/q;

    iput-object p5, p0, Ln/h;->k:Ljava/lang/Object;

    check-cast p6, LE2/m;

    iput-object p6, p0, Ln/h;->h:Lq2/e;

    iput p7, p0, Ln/h;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lq/n;LD2/a;LA/w;LV/q;ZLR/a;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ln/h;->e:I

    .line 2
    iput-object p1, p0, Ln/h;->j:Ljava/lang/Object;

    iput-object p2, p0, Ln/h;->k:Ljava/lang/Object;

    iput-object p3, p0, Ln/h;->l:Ljava/io/Serializable;

    iput-object p4, p0, Ln/h;->f:LV/q;

    iput-boolean p5, p0, Ln/h;->g:Z

    iput-object p6, p0, Ln/h;->h:Lq2/e;

    iput p7, p0, Ln/h;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ZLV/q;Ln/v;Ln/w;Ljava/lang/String;LR/a;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ln/h;->e:I

    .line 3
    iput-boolean p1, p0, Ln/h;->g:Z

    iput-object p2, p0, Ln/h;->f:LV/q;

    iput-object p3, p0, Ln/h;->j:Ljava/lang/Object;

    iput-object p4, p0, Ln/h;->k:Ljava/lang/Object;

    iput-object p5, p0, Ln/h;->l:Ljava/io/Serializable;

    iput-object p6, p0, Ln/h;->h:Lq2/e;

    iput p7, p0, Ln/h;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Ln/h;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/h;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object p1, p0, Ln/h;->h:Lq2/e;

    move-object v6, p1

    check-cast v6, LE2/m;

    iget-object p1, p0, Ln/h;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lq/b;

    iget-object v4, p0, Ln/h;->f:LV/q;

    iget-object p1, p0, Ln/h;->l:Ljava/io/Serializable;

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    iget-boolean v2, p0, Ln/h;->g:Z

    iget-object p1, p0, Ln/h;->k:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LD2/f;

    invoke-static/range {v1 .. v8}, Lq/o;->b(Ljava/lang/String;ZLq/b;LV/q;LD2/f;LD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/h;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, Ln/h;->h:Lq2/e;

    move-object v5, p1

    check-cast v5, LR/a;

    iget-object p1, p0, Ln/h;->l:Ljava/io/Serializable;

    move-object v2, p1

    check-cast v2, LA/w;

    iget-object v3, p0, Ln/h;->f:LV/q;

    iget-object p1, p0, Ln/h;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lq/n;

    iget-object p1, p0, Ln/h;->k:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LD2/a;

    iget-boolean v4, p0, Ln/h;->g:Z

    invoke-static/range {v0 .. v7}, Ld1/S;->b(Lq/n;LD2/a;LA/w;LV/q;ZLR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln/h;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, Ln/h;->h:Lq2/e;

    move-object v5, p1

    check-cast v5, LR/a;

    iget-object p1, p0, Ln/h;->j:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ln/v;

    iget-object p1, p0, Ln/h;->k:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ln/w;

    iget-boolean v0, p0, Ln/h;->g:Z

    iget-object v1, p0, Ln/h;->f:LV/q;

    iget-object p1, p0, Ln/h;->l:Ljava/io/Serializable;

    move-object v4, p1

    check-cast v4, Ljava/lang/String;

    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/a;->b(ZLV/q;Ln/v;Ln/w;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
