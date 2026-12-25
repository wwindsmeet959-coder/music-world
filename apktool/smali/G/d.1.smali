.class public final LG/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LR/a;

.field public final synthetic g:LD2/a;

.field public final synthetic h:LV/q;

.field public final synthetic i:LD2/e;

.field public final synthetic j:LD2/e;

.field public final synthetic k:Z

.field public final synthetic l:LG/s;

.field public final synthetic m:Lt/Z;

.field public final synthetic n:Ls/i;

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;II)V
    .locals 0

    iput p11, p0, LG/d;->e:I

    iput-object p1, p0, LG/d;->f:LR/a;

    iput-object p2, p0, LG/d;->g:LD2/a;

    iput-object p3, p0, LG/d;->h:LV/q;

    iput-object p4, p0, LG/d;->i:LD2/e;

    iput-object p5, p0, LG/d;->j:LD2/e;

    iput-boolean p6, p0, LG/d;->k:Z

    iput-object p7, p0, LG/d;->l:LG/s;

    iput-object p8, p0, LG/d;->m:Lt/Z;

    iput-object p9, p0, LG/d;->n:Ls/i;

    iput p10, p0, LG/d;->o:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LG/d;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/d;->o:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object v1, p0, LG/d;->f:LR/a;

    iget-boolean v6, p0, LG/d;->k:Z

    iget-object v7, p0, LG/d;->l:LG/s;

    iget-object v2, p0, LG/d;->g:LD2/a;

    iget-object v3, p0, LG/d;->h:LV/q;

    iget-object v4, p0, LG/d;->i:LD2/e;

    iget-object v5, p0, LG/d;->j:LD2/e;

    iget-object v8, p0, LG/d;->m:Lt/Z;

    iget-object v9, p0, LG/d;->n:Ls/i;

    invoke-static/range {v1 .. v11}, LG/y;->b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v9, p1

    check-cast v9, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/d;->o:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v10

    iget-object v0, p0, LG/d;->f:LR/a;

    iget-boolean v5, p0, LG/d;->k:Z

    iget-object v6, p0, LG/d;->l:LG/s;

    iget-object v1, p0, LG/d;->g:LD2/a;

    iget-object v2, p0, LG/d;->h:LV/q;

    iget-object v3, p0, LG/d;->i:LD2/e;

    iget-object v4, p0, LG/d;->j:LD2/e;

    iget-object v7, p0, LG/d;->m:Lt/Z;

    iget-object v8, p0, LG/d;->n:Ls/i;

    invoke-static/range {v0 .. v10}, LG/e;->b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
