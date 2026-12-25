.class public final LF0/c;
.super La/a;
.source "SourceFile"


# instance fields
.field public final l:Ljava/lang/CharSequence;

.field public final m:Landroid/text/TextPaint;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/c;->l:Ljava/lang/CharSequence;

    iput-object p2, p0, LF0/c;->m:Landroid/text/TextPaint;

    return-void
.end method


# virtual methods
.method public final v0(I)I
    .locals 3

    iget-object v0, p0, LF0/c;->l:Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    iget-object v2, p0, LF0/c;->m:Landroid/text/TextPaint;

    invoke-static {v2, v0, v1, p1}, LA0/b;->A(Landroid/text/TextPaint;Ljava/lang/CharSequence;II)I

    move-result p1

    return p1
.end method

.method public final w0(I)I
    .locals 3

    iget-object v0, p0, LF0/c;->l:Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    iget-object v2, p0, LF0/c;->m:Landroid/text/TextPaint;

    invoke-static {v2, v0, v1, p1}, LA0/b;->c(Landroid/text/TextPaint;Ljava/lang/CharSequence;II)I

    move-result p1

    return p1
.end method
