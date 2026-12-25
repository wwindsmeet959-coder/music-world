.class public final LZ1/L;
.super LZ1/Z;
.source "SourceFile"


# static fields
.field public static final i:LZ1/L;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LZ1/L;

    invoke-direct {v0}, LZ1/Z;-><init>()V

    sput-object v0, LZ1/L;->i:LZ1/L;

    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LZ1/Z;->h:LZ1/E0;

    return-object v0
.end method
