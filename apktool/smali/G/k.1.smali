.class public final LG/k;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LG/l;


# direct methods
.method public synthetic constructor <init>(LG/l;I)V
    .locals 0

    iput p2, p0, LG/k;->e:I

    iput-object p1, p0, LG/k;->f:LG/l;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LG/k;->f:LG/l;

    iget v1, p0, LG/k;->e:I

    packed-switch v1, :pswitch_data_0

    sget-object v1, LG/B;->b:LJ/z;

    invoke-static {v0, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LG/z;

    if-nez v1, :cond_0

    iget-object v1, v0, LG/l;->w:LF/y;

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Lu0/n;->J0(Lu0/m;)V

    goto :goto_1

    :cond_0
    iget-object v1, v0, LG/l;->w:LF/y;

    if-nez v1, :cond_2

    new-instance v6, LA/G;

    const/4 v1, 0x2

    invoke-direct {v6, v1, v0}, LA/G;-><init>(ILjava/lang/Object;)V

    new-instance v7, LG/k;

    const/4 v1, 0x0

    invoke-direct {v7, v0, v1}, LG/k;-><init>(LG/l;I)V

    sget-object v1, LF/w;->a:Lo/m0;

    sget-boolean v1, LF/C;->a:Z

    iget-object v3, v0, LG/l;->s:Ls/i;

    iget-boolean v4, v0, LG/l;->t:Z

    iget v5, v0, LG/l;->u:F

    if-eqz v1, :cond_1

    new-instance v1, LF/d;

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, LF/d;-><init>(Ls/i;ZFLA/G;LG/k;)V

    goto :goto_0

    :cond_1
    new-instance v1, LF/b;

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, LF/y;-><init>(Ls/i;ZFLA/G;LG/k;)V

    :goto_0
    invoke-virtual {v0, v1}, Lu0/n;->I0(Lu0/m;)V

    iput-object v1, v0, LG/l;->w:LF/y;

    :cond_2
    :goto_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    sget-object v1, LG/B;->b:LJ/z;

    invoke-static {v0, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LG/z;

    if-eqz v0, :cond_3

    iget-object v0, v0, LG/z;->b:LF/h;

    if-nez v0, :cond_4

    :cond_3
    sget-object v0, LG/A;->a:LF/h;

    :cond_4
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
