.class public final LG/m;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LV/q;

.field public final synthetic h:J

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/String;LV/q;JII)V
    .locals 0

    iput p7, p0, LG/m;->e:I

    iput-object p1, p0, LG/m;->j:Ljava/lang/Object;

    iput-object p2, p0, LG/m;->f:Ljava/lang/String;

    iput-object p3, p0, LG/m;->g:LV/q;

    iput-wide p4, p0, LG/m;->h:J

    iput p6, p0, LG/m;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LG/m;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/m;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LG/m;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Li0/I;

    iget-object v2, p0, LG/m;->f:Ljava/lang/String;

    iget-object v3, p0, LG/m;->g:LV/q;

    iget-wide v4, p0, LG/m;->h:J

    invoke-static/range {v1 .. v7}, LG/n;->b(Li0/I;Ljava/lang/String;LV/q;JLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LG/m;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, LG/m;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Li0/f;

    iget-object v1, p0, LG/m;->f:Ljava/lang/String;

    iget-object v2, p0, LG/m;->g:LV/q;

    iget-wide v3, p0, LG/m;->h:J

    invoke-static/range {v0 .. v6}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
