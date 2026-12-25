.class public final Lu/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LV/q;

.field public final synthetic g:Lu/w;

.field public final synthetic h:Lt/Z;

.field public final synthetic i:Z

.field public final synthetic j:Lr/m;

.field public final synthetic k:Z

.field public final synthetic l:LD2/c;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LV/q;Lu/w;Lt/Z;ZLjava/lang/Object;Ljava/lang/Object;Lr/m;ZLD2/c;II)V
    .locals 0

    iput p11, p0, Lu/b;->e:I

    iput-object p1, p0, Lu/b;->f:LV/q;

    iput-object p2, p0, Lu/b;->g:Lu/w;

    iput-object p3, p0, Lu/b;->h:Lt/Z;

    iput-boolean p4, p0, Lu/b;->i:Z

    iput-object p5, p0, Lu/b;->n:Ljava/lang/Object;

    iput-object p6, p0, Lu/b;->o:Ljava/lang/Object;

    iput-object p7, p0, Lu/b;->j:Lr/m;

    iput-boolean p8, p0, Lu/b;->k:Z

    iput-object p9, p0, Lu/b;->l:LD2/c;

    iput p10, p0, Lu/b;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lu/b;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lu/b;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object p1, p0, Lu/b;->o:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LV/h;

    iget-object v7, p0, Lu/b;->j:Lr/m;

    iget-object v1, p0, Lu/b;->f:LV/q;

    iget-object v2, p0, Lu/b;->g:Lu/w;

    iget-object v3, p0, Lu/b;->h:Lt/Z;

    iget-boolean v4, p0, Lu/b;->i:Z

    iget-object p1, p0, Lu/b;->n:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lt/e;

    iget-boolean v8, p0, Lu/b;->k:Z

    iget-object v9, p0, Lu/b;->l:LD2/c;

    invoke-static/range {v1 .. v11}, Le1/f;->c(LV/q;Lu/w;Lt/Z;ZLt/e;LV/h;Lr/m;ZLD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v9, p1

    check-cast v9, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lu/b;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v10

    iget-object p1, p0, Lu/b;->o:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LV/c;

    iget-object v6, p0, Lu/b;->j:Lr/m;

    iget-object v0, p0, Lu/b;->f:LV/q;

    iget-object v1, p0, Lu/b;->g:Lu/w;

    iget-object v2, p0, Lu/b;->h:Lt/Z;

    iget-boolean v3, p0, Lu/b;->i:Z

    iget-object p1, p0, Lu/b;->n:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lt/g;

    iget-boolean v7, p0, Lu/b;->k:Z

    iget-object v8, p0, Lu/b;->l:LD2/c;

    invoke-static/range {v0 .. v10}, Le1/f;->b(LV/q;Lu/w;Lt/Z;ZLt/g;LV/c;Lr/m;ZLD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
