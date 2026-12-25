.class public final LL0/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/g;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LL0/c;->e:I

    iput-object p2, p0, LL0/c;->f:Ljava/lang/Object;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LL0/c;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    check-cast p2, Landroid/database/sqlite/SQLiteCursorDriver;

    check-cast p3, Ljava/lang/String;

    check-cast p4, Landroid/database/sqlite/SQLiteQuery;

    new-instance p1, Lz1/h;

    invoke-static {p4}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-direct {p1, p4}, Lz1/h;-><init>(Landroid/database/sqlite/SQLiteProgram;)V

    iget-object v0, p0, LL0/c;->f:Ljava/lang/Object;

    check-cast v0, Ly1/d;

    invoke-interface {v0, p1}, Ly1/d;->i(Ly1/c;)V

    new-instance p1, Landroid/database/sqlite/SQLiteCursor;

    invoke-direct {p1, p2, p3, p4}, Landroid/database/sqlite/SQLiteCursor;-><init>(Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)V

    return-object p1

    :pswitch_0
    check-cast p1, LI0/l;

    check-cast p2, LI0/y;

    check-cast p3, LI0/s;

    iget p3, p3, LI0/s;->a:I

    check-cast p4, LI0/t;

    iget p4, p4, LI0/t;->a:I

    iget-object v0, p0, LL0/c;->f:Ljava/lang/Object;

    check-cast v0, LL0/d;

    iget-object v1, v0, LL0/d;->h:LI0/k;

    check-cast v1, LI0/m;

    invoke-virtual {v1, p1, p2, p3, p4}, LI0/m;->b(LI0/l;LI0/y;II)LI0/M;

    move-result-object p1

    instance-of p2, p1, LI0/L;

    const-string p3, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez p2, :cond_0

    new-instance p2, LI0/h;

    iget-object p4, v0, LL0/d;->m:LI0/h;

    invoke-direct {p2, p1, p4}, LI0/h;-><init>(LI0/M;LI0/h;)V

    iput-object p2, v0, LL0/d;->m:LI0/h;

    iget-object p1, p2, LI0/h;->g:Ljava/lang/Object;

    invoke-static {p3, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/graphics/Typeface;

    goto :goto_0

    :cond_0
    check-cast p1, LI0/L;

    iget-object p1, p1, LI0/L;->d:Ljava/lang/Object;

    invoke-static {p3, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/graphics/Typeface;

    :goto_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
