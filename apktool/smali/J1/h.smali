.class public final LJ1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ1/g;


# instance fields
.field public final a:Ljava/io/File;


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ1/h;->a:Ljava/io/File;

    return-void
.end method


# virtual methods
.method public final a(Lu2/d;)Ljava/lang/Object;
    .locals 5

    new-instance p1, LJ1/m;

    sget-object v0, Lu3/z;->e:Ljava/lang/String;

    iget-object v0, p0, LJ1/h;->a:Ljava/io/File;

    invoke-static {v0}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v1

    sget-object v2, Lu3/o;->a:Lu3/v;

    new-instance v3, LH1/m;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v2, v4, v4}, LH1/m;-><init>(Lu3/z;Lu3/o;Ljava/lang/String;Ljava/io/Closeable;)V

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v1

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v2, "getName(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v2, 0x2e

    const-string v4, ""

    invoke-static {v0, v2, v4}, LN2/o;->X0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LH1/f;->f:LH1/f;

    invoke-direct {p1, v3, v0, v1}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object p1
.end method
