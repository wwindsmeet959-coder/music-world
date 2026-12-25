.class public final LE0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE0/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LE0/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LE0/b;->a:LE0/b;

    return-void
.end method


# virtual methods
.method public final a(LE0/A;Landroid/graphics/RectF;ILD2/e;)[I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE0/A;",
            "Landroid/graphics/RectF;",
            "I",
            "LD2/e;",
            ")[I"
        }
    .end annotation

    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    sget-object p3, LF0/b;->a:LF0/b;

    new-instance v0, LA/A;

    iget-object v1, p1, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {p1}, LE0/A;->j()LF0/f;

    move-result-object v2

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p3, v0}, LF0/b;->a(LF0/e;)Landroid/text/SegmentFinder;

    move-result-object p3

    goto :goto_0

    :cond_0
    invoke-static {}, LA/t;->t()V

    iget-object p3, p1, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {p3}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object p3

    iget-object v0, p1, LE0/A;->a:Landroid/text/TextPaint;

    invoke-static {p3, v0}, LA/t;->l(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/GraphemeClusterSegmentFinder;

    move-result-object p3

    invoke-static {p3}, LA/t;->m(Ljava/lang/Object;)Landroid/text/SegmentFinder;

    move-result-object p3

    :goto_0
    iget-object p1, p1, LE0/A;->f:Landroid/text/Layout;

    new-instance v0, LE0/a;

    invoke-direct {v0, p4}, LE0/a;-><init>(LD2/e;)V

    invoke-static {p1, p2, p3, v0}, LA/t;->y(Landroid/text/Layout;Landroid/graphics/RectF;Landroid/text/SegmentFinder;LE0/a;)[I

    move-result-object p1

    return-object p1
.end method
